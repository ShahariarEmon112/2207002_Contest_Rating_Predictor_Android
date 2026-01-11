package com.contestpredictor.android.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.adapter.LeaderboardContestAdapter;
import com.contestpredictor.android.adapter.LeaderboardEntryAdapter;
import com.contestpredictor.android.adapter.RegisteredUsersAdapter;
import com.contestpredictor.android.database.LeaderboardContestEntity;
import com.contestpredictor.android.database.LeaderboardEntryEntity;
import com.contestpredictor.android.repository.LeaderboardRepository;
import com.contestpredictor.android.util.PreferencesManager;
import com.contestpredictor.android.ui.adapter.CombinedLeaderboardAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Activity for managing KUET Team Formation Leaderboard
 * Matches desktop AdminManageLeaderboardController functionality
 */
public class ManageLeaderboardActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ProgressBar progressBar;
    private FloatingActionButton fabAdd;
    private TextView emptyTextView;

    private LinearLayout contestsContainer;
    private LinearLayout standingsContainer;
    private LinearLayout overallContainer;

    private RecyclerView contestsRecyclerView;
    private RecyclerView standingsContestRecyclerView;
    private RecyclerView registeredUsersRecyclerView;
    private RecyclerView standingsRecyclerView;
    private RecyclerView combinedRecyclerView;

    private TextView selectedContestTextView;
    private TextView registeredUsersCountTextView;

    private EditText usernameField;
    private EditText solveCountField;
    private EditText penaltyField;
    private EditText timeField;

    private Button addEntryButton;
    private Button updateEntryButton;
    private Button deleteEntryButton;
    private Button viewOverallButton;
    private Button finalizeButton;
    private Button refreshButton;
    
    private LeaderboardRepository leaderboardRepository;
    private ExecutorService executor;
    private PreferencesManager preferencesManager;
    
    private LeaderboardContestAdapter contestAdapter;
    private LeaderboardContestAdapter standingsContestAdapter;
    private LeaderboardEntryAdapter entryAdapter;
    private RegisteredUsersAdapter registeredUsersAdapter;
    private CombinedLeaderboardAdapter combinedAdapter;
    
    private String selectedContestId;
    private int currentTab = 0; // 0: Contests, 1: Standings, 2: Combined Leaderboard

    private List<com.contestpredictor.android.model.LeaderboardContest> cachedContests = new ArrayList<>();
    private List<com.contestpredictor.android.model.LeaderboardEntry> cachedStandings = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_leaderboard);

        preferencesManager = PreferencesManager.getInstance(this);
        if (!preferencesManager.isAdminLoggedIn()) {
            finish();
            return;
        }

        leaderboardRepository = LeaderboardRepository.getInstance(this);
        executor = Executors.newSingleThreadExecutor();

        setupToolbar();
        initializeViews();
        setupTabs();
        setupRecyclerView();
        loadContests();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("KUET Team Leaderboard");
        }
    }

    private void initializeViews() {
        tabLayout = findViewById(R.id.tabLayout);
        progressBar = findViewById(R.id.progressBar);
        fabAdd = findViewById(R.id.fabAdd);
        emptyTextView = findViewById(R.id.emptyTextView);

        contestsContainer = findViewById(R.id.contestsContainer);
        standingsContainer = findViewById(R.id.standingsContainer);
        overallContainer = findViewById(R.id.overallContainer);

        contestsRecyclerView = findViewById(R.id.contestsRecyclerView);
        standingsContestRecyclerView = findViewById(R.id.standingsContestRecyclerView);
        registeredUsersRecyclerView = findViewById(R.id.registeredUsersRecyclerView);
        standingsRecyclerView = findViewById(R.id.standingsRecyclerView);
        combinedRecyclerView = findViewById(R.id.combinedRecyclerView);

        selectedContestTextView = findViewById(R.id.selectedContestTextView);
        registeredUsersCountTextView = findViewById(R.id.registeredUsersCountTextView);

        usernameField = findViewById(R.id.usernameField);
        solveCountField = findViewById(R.id.solveCountField);
        penaltyField = findViewById(R.id.penaltyField);
        timeField = findViewById(R.id.timeField);

        addEntryButton = findViewById(R.id.addEntryButton);
        updateEntryButton = findViewById(R.id.updateEntryButton);
        deleteEntryButton = findViewById(R.id.deleteEntryButton);
        viewOverallButton = findViewById(R.id.viewOverallButton);
        finalizeButton = findViewById(R.id.finalizeButton);
        refreshButton = findViewById(R.id.refreshButton);

        fabAdd.setOnClickListener(v -> handleFabClick());

        addEntryButton.setOnClickListener(v -> handleAddEntryFromForm());
        updateEntryButton.setOnClickListener(v -> handleUpdateEntryFromForm());
        deleteEntryButton.setOnClickListener(v -> handleDeleteEntryFromForm());
        viewOverallButton.setOnClickListener(v -> {
            TabLayout.Tab tab = tabLayout.getTabAt(2);
            if (tab != null) tab.select();
        });
        finalizeButton.setOnClickListener(v -> finalizeSelectedContest());
        refreshButton.setOnClickListener(v -> {
            loadContests();
            if (selectedContestId != null) {
                loadRegisteredUsers(selectedContestId);
                loadStandings(selectedContestId);
            }
        });

        // Disable entry actions until a contest is selected
        setEntryControlsEnabled(false);
    }

    private void setupTabs() {
        tabLayout.addTab(tabLayout.newTab().setText("Contests"));
        tabLayout.addTab(tabLayout.newTab().setText("Standings"));
        tabLayout.addTab(tabLayout.newTab().setText("Overall Leaderboard"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentTab = tab.getPosition();
                updateUIForTab();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                currentTab = tab.getPosition();
                updateUIForTab();
            }
        });
    }

    private void showContent() {
        emptyTextView.setVisibility(View.GONE);
    }

    private void setupRecyclerView() {
        contestsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        standingsContestRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        registeredUsersRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        standingsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        combinedRecyclerView.setLayoutManager(new LinearLayoutManager(this));

        registeredUsersAdapter = new RegisteredUsersAdapter(username -> {
            usernameField.setText(username);
            loadUserEntryIfExists(username);
        });
        registeredUsersRecyclerView.setAdapter(registeredUsersAdapter);
    }

    private void updateUIForTab() {
        emptyTextView.setVisibility(View.GONE);
        switch (currentTab) {
            case 0: // Contests
                fabAdd.show();
                contestsContainer.setVisibility(View.VISIBLE);
                standingsContainer.setVisibility(View.GONE);
                overallContainer.setVisibility(View.GONE);
                loadContests();
                break;
            case 1: // Standings
                fabAdd.hide();
                contestsContainer.setVisibility(View.GONE);
                standingsContainer.setVisibility(View.VISIBLE);
                overallContainer.setVisibility(View.GONE);
                if (selectedContestId == null) {
                    selectedContestTextView.setText("No contest selected (select from list above)");
                    setEntryControlsEnabled(false);
                } else {
                    setEntryControlsEnabled(true);
                    loadRegisteredUsers(selectedContestId);
                    loadStandings(selectedContestId);
                }
                break;
            case 2: // Combined Leaderboard
                fabAdd.hide();
                contestsContainer.setVisibility(View.GONE);
                standingsContainer.setVisibility(View.GONE);
                overallContainer.setVisibility(View.VISIBLE);
                loadCombinedLeaderboard();
                break;
        }
    }

    private void handleFabClick() {
        switch (currentTab) {
            case 0: // Create new contest
                showCreateContestDialog();
                break;
        }
    }

    private void loadContests() {
        progressBar.setVisibility(View.VISIBLE);
        emptyTextView.setVisibility(View.GONE);

        // Best-effort cloud sync -> local Room, then load from Room.
        leaderboardRepository.syncFromFirestore(() -> leaderboardRepository.getAllContests(new LeaderboardRepository.ContestsCallback() {
            @Override
            public void onSuccess(List<com.contestpredictor.android.model.LeaderboardContest> contests) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    cachedContests = contests != null ? contests : new ArrayList<>();
                    if (contests.isEmpty()) {
                        emptyTextView.setVisibility(View.VISIBLE);
                        emptyTextView.setText("No leaderboard contests yet");
                    } else {
                        showContent();

                        contestAdapter = new LeaderboardContestAdapter(contests,
                                contest -> {
                                    selectContest(contest);
                                    TabLayout.Tab standingsTab = tabLayout.getTabAt(1);
                                    if (standingsTab != null) standingsTab.select();
                                },
                                contest -> deleteContest(contest));
                        contestsRecyclerView.setAdapter(contestAdapter);

                        // Contest selector list inside the Standings tab (no delete)
                        standingsContestAdapter = new LeaderboardContestAdapter(contests,
                            ManageLeaderboardActivity.this::selectContest,
                            null);
                        standingsContestRecyclerView.setAdapter(standingsContestAdapter);
                    }
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    emptyTextView.setVisibility(View.VISIBLE);
                    emptyTextView.setText("Error: " + message);
                });
            }
        }));
    }

    private void loadStandings(String contestId) {
        progressBar.setVisibility(View.VISIBLE);
        emptyTextView.setVisibility(View.GONE);
        
        leaderboardRepository.getContestStandings(contestId, 
            new LeaderboardRepository.EntriesCallback() {
                @Override
                public void onSuccess(List<com.contestpredictor.android.model.LeaderboardEntry> entries) {
                    runOnUiThread(() -> {
                        progressBar.setVisibility(View.GONE);
                        cachedStandings = entries != null ? entries : new ArrayList<>();
                        showContent();
                        entryAdapter = new LeaderboardEntryAdapter(cachedStandings,
                            ManageLeaderboardActivity.this::fillFormFromEntry,
                            ManageLeaderboardActivity.this::deleteStanding);
                        standingsRecyclerView.setAdapter(entryAdapter);
                        if (cachedStandings.isEmpty()) {
                            Toast.makeText(ManageLeaderboardActivity.this,
                                    "No standings yet for this contest", Toast.LENGTH_SHORT).show();
                        }
                    });
                }

                @Override
                public void onError(String message) {
                    runOnUiThread(() -> {
                        progressBar.setVisibility(View.GONE);
                        Toast.makeText(ManageLeaderboardActivity.this,
                                "Error: " + message, Toast.LENGTH_SHORT).show();
                    });
                }
            });
    }

    private void loadCombinedLeaderboard() {
        progressBar.setVisibility(View.VISIBLE);
        emptyTextView.setVisibility(View.GONE);
        
        leaderboardRepository.getCombinedLeaderboard(
            new LeaderboardRepository.CombinedCallback() {
                @Override
                public void onSuccess(List<com.contestpredictor.android.model.CombinedLeaderboardEntry> entries) {
                    runOnUiThread(() -> {
                        progressBar.setVisibility(View.GONE);
                        if (entries.isEmpty()) {
                            emptyTextView.setVisibility(View.VISIBLE);
                            emptyTextView.setText("No combined leaderboard data yet");
                        } else {
                            showContent();
                            if (combinedAdapter == null) {
                                combinedAdapter = new CombinedLeaderboardAdapter();
                            }
                            combinedRecyclerView.setAdapter(combinedAdapter);
                            combinedAdapter.setEntries(entries);
                        }
                    });
                }

                @Override
                public void onError(String message) {
                    runOnUiThread(() -> {
                        progressBar.setVisibility(View.GONE);
                        emptyTextView.setVisibility(View.VISIBLE);
                        emptyTextView.setText("Error: " + message);
                    });
                }
            });
    }

    private void showCreateContestDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_create_leaderboard_contest, null);
        
        EditText contestIdEdit = dialogView.findViewById(R.id.contestIdEditText);
        EditText contestNameEdit = dialogView.findViewById(R.id.contestNameEditText);
        EditText descriptionEdit = dialogView.findViewById(R.id.descriptionEditText);
        EditText maxProblemsEdit = dialogView.findViewById(R.id.maxProblemsEditText);
        
        builder.setView(dialogView)
            .setTitle("Create Leaderboard Contest")
            .setPositiveButton("Create", (dialog, which) -> {
                String contestId = contestIdEdit.getText().toString().trim();
                String name = contestNameEdit.getText().toString().trim();
                String description = descriptionEdit.getText().toString().trim();
                String maxProblems = maxProblemsEdit.getText().toString().trim();
                
                if (contestId.isEmpty() || name.isEmpty()) {
                    Toast.makeText(this, "Contest ID and Name required", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                createContest(contestId, name, description, 
                    maxProblems.isEmpty() ? 10 : Integer.parseInt(maxProblems));
            })
            .setNegativeButton("Cancel", null)
            .show();
    }

    private void fillFormFromEntry(com.contestpredictor.android.model.LeaderboardEntry entry) {
        if (entry == null) return;
        usernameField.setText(entry.getUsername());
        solveCountField.setText(String.valueOf(entry.getSolveCount()));
        penaltyField.setText(String.valueOf(entry.getTotalPenalty()));
        long minutes = entry.getTotalTime() <= 0 ? 0 : (entry.getTotalTime() / 60000L);
        timeField.setText(String.valueOf(minutes));
    }

    private void createContest(String contestId, String name, String description, int maxProblems) {
        progressBar.setVisibility(View.VISIBLE);
        
        com.contestpredictor.android.model.LeaderboardContest contest = 
            new com.contestpredictor.android.model.LeaderboardContest(
                contestId, name, description,
                System.currentTimeMillis(), 
                System.currentTimeMillis() + 86400000, // 1 day later
                maxProblems, "admin");
        
        leaderboardRepository.createContest(contest, new LeaderboardRepository.CreateCallback() {
            @Override
            public void onSuccess() {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ManageLeaderboardActivity.this, 
                        "Contest created!", Toast.LENGTH_SHORT).show();
                    loadContests();
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ManageLeaderboardActivity.this, 
                        "Error: " + message, Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void addOrUpdateStanding(String username, int solveCount, int penalty, long totalTimeMs, AlertDialog dialog) {
        progressBar.setVisibility(View.VISIBLE);
        
        com.contestpredictor.android.model.LeaderboardEntry entry = 
            new com.contestpredictor.android.model.LeaderboardEntry(
                username, selectedContestId, 0, solveCount, penalty, totalTimeMs);

        leaderboardRepository.addEntry(entry, new LeaderboardRepository.UpdateCallback() {
            @Override
            public void onSuccess() {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ManageLeaderboardActivity.this, 
                        "Standing saved!", Toast.LENGTH_SHORT).show();
                    if (dialog != null) dialog.dismiss();
                    loadStandings(selectedContestId);
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ManageLeaderboardActivity.this, 
                        "Error: " + message, Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void updateStanding(String username, int solveCount, int penalty, long totalTimeMs, AlertDialog dialog) {
        progressBar.setVisibility(View.VISIBLE);

        com.contestpredictor.android.model.LeaderboardEntry entry =
                new com.contestpredictor.android.model.LeaderboardEntry(
                        username, selectedContestId, 0, solveCount, penalty, totalTimeMs);

        leaderboardRepository.updateEntry(entry, new LeaderboardRepository.UpdateCallback() {
            @Override
            public void onSuccess() {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ManageLeaderboardActivity.this,
                            "Standing updated!", Toast.LENGTH_SHORT).show();
                    if (dialog != null) dialog.dismiss();
                    loadStandings(selectedContestId);
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ManageLeaderboardActivity.this,
                            message != null ? message : "Failed to update standing",
                            Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void deleteContest(com.contestpredictor.android.model.LeaderboardContest contest) {
        new AlertDialog.Builder(this)
            .setTitle("Delete Contest")
            .setMessage("Delete \"" + contest.getContestName() + "\"?")
            .setPositiveButton("Delete", (dialog, which) -> {
                progressBar.setVisibility(View.VISIBLE);
                leaderboardRepository.deleteContest(contest, new LeaderboardRepository.UpdateCallback() {
                    @Override
                    public void onSuccess() {
                        runOnUiThread(() -> {
                            progressBar.setVisibility(View.GONE);
                            Toast.makeText(ManageLeaderboardActivity.this,
                                    "Contest deleted", Toast.LENGTH_SHORT).show();
                            loadContests();
                        });
                    }

                    @Override
                    public void onError(String message) {
                        runOnUiThread(() -> {
                            progressBar.setVisibility(View.GONE);
                            Toast.makeText(ManageLeaderboardActivity.this,
                                    message != null ? message : "Failed to delete contest",
                                    Toast.LENGTH_SHORT).show();
                        });
                    }
                });
            })
            .setNegativeButton("Cancel", null)
            .show();
    }

    private void deleteStanding(com.contestpredictor.android.model.LeaderboardEntry entry) {
        if (entry == null) return;
        new AlertDialog.Builder(this)
                .setTitle("Delete Entry")
                .setMessage("Delete entry for \"" + entry.getUsername() + "\"?")
                .setPositiveButton("Delete", (d, w) -> {
                    progressBar.setVisibility(View.VISIBLE);
                    leaderboardRepository.deleteEntry(entry.getContestId(), entry.getUsername(),
                            new LeaderboardRepository.UpdateCallback() {
                                @Override
                                public void onSuccess() {
                                    runOnUiThread(() -> {
                                        progressBar.setVisibility(View.GONE);
                                        Toast.makeText(ManageLeaderboardActivity.this,
                                                "Entry deleted", Toast.LENGTH_SHORT).show();
                                        loadStandings(selectedContestId);
                                    });
                                }

                                @Override
                                public void onError(String message) {
                                    runOnUiThread(() -> {
                                        progressBar.setVisibility(View.GONE);
                                        Toast.makeText(ManageLeaderboardActivity.this,
                                                message != null ? message : "Failed to delete entry",
                                                Toast.LENGTH_SHORT).show();
                                    });
                                }
                            });
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void finalizeSelectedContest() {
        if (selectedContestId == null) return;

        new AlertDialog.Builder(this)
                .setTitle("Finalize Standings")
                .setMessage("Finalize this contest? This will lock standings.")
                .setPositiveButton("Finalize", (dialog, which) -> {
                    progressBar.setVisibility(View.VISIBLE);
                    leaderboardRepository.finalizeContest(selectedContestId, new LeaderboardRepository.UpdateCallback() {
                        @Override
                        public void onSuccess() {
                            runOnUiThread(() -> {
                                progressBar.setVisibility(View.GONE);
                                Toast.makeText(ManageLeaderboardActivity.this,
                                        "Standings finalized", Toast.LENGTH_SHORT).show();
                                loadStandings(selectedContestId);
                            });
                        }

                        @Override
                        public void onError(String message) {
                            runOnUiThread(() -> {
                                progressBar.setVisibility(View.GONE);
                                Toast.makeText(ManageLeaderboardActivity.this,
                                        message != null ? message : "Failed to finalize",
                                        Toast.LENGTH_SHORT).show();
                            });
                        }
                    });
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void showRegisteredUsersDialog() {
        if (selectedContestId == null) return;
        progressBar.setVisibility(View.VISIBLE);
        leaderboardRepository.getRegisteredUsersForContest(selectedContestId, new LeaderboardRepository.UsersCallback() {
            @Override
            public void onSuccess(List<String> usernames) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    if (usernames == null || usernames.isEmpty()) {
                        Toast.makeText(ManageLeaderboardActivity.this, "No registered users", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    String[] items = usernames.toArray(new String[0]);
                    new AlertDialog.Builder(ManageLeaderboardActivity.this)
                            .setTitle("Registered Users (" + items.length + ")")
                            .setItems(items, null)
                            .setPositiveButton("OK", null)
                            .show();
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ManageLeaderboardActivity.this,
                            message != null ? message : "Failed to load registered users",
                            Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void showEmptyState(String message) {
        emptyTextView.setVisibility(View.VISIBLE);
        emptyTextView.setText(message);
    }

    private void setEntryControlsEnabled(boolean enabled) {
        addEntryButton.setEnabled(enabled);
        updateEntryButton.setEnabled(enabled);
        deleteEntryButton.setEnabled(enabled);
        finalizeButton.setEnabled(enabled);
    }

    private void selectContest(com.contestpredictor.android.model.LeaderboardContest contest) {
        if (contest == null) return;
        selectedContestId = contest.getContestId();
        selectedContestTextView.setText("Selected: " + contest.getContestName() + " (" + contest.getContestId() + ")");
        setEntryControlsEnabled(true);
        loadRegisteredUsers(selectedContestId);
        loadStandings(selectedContestId);
    }

    private void loadRegisteredUsers(String contestId) {
        if (contestId == null) return;
        progressBar.setVisibility(View.VISIBLE);
        leaderboardRepository.getRegisteredUsersForContest(contestId, new LeaderboardRepository.UsersCallback() {
            @Override
            public void onSuccess(List<String> usernames) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    List<String> users = usernames != null ? usernames : new ArrayList<>();
                    registeredUsersCountTextView.setText("Registered Users (" + users.size() + ")");
                    registeredUsersAdapter.setUsers(users);
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(ManageLeaderboardActivity.this,
                            message != null ? message : "Failed to load registered users",
                            Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void loadUserEntryIfExists(String username) {
        if (username == null || username.trim().isEmpty()) return;
        for (com.contestpredictor.android.model.LeaderboardEntry entry : cachedStandings) {
            if (entry != null && username.equals(entry.getUsername())) {
                fillFormFromEntry(entry);
                return;
            }
        }
        solveCountField.setText("");
        penaltyField.setText("");
        timeField.setText("");
    }

    private void handleAddEntryFromForm() {
        if (selectedContestId == null) {
            Toast.makeText(this, "Select a contest first", Toast.LENGTH_SHORT).show();
            return;
        }
        String username = usernameField.getText().toString().trim();
        if (username.isEmpty()) {
            usernameField.setError("Username required");
            return;
        }
        int solves;
        int penalty;
        int minutes;
        try {
            solves = parseIntOrZero(solveCountField.getText().toString().trim());
            penalty = parseIntOrZero(penaltyField.getText().toString().trim());
            minutes = parseIntOrZero(timeField.getText().toString().trim());
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Solve/Penalty/Time must be numbers", Toast.LENGTH_SHORT).show();
            return;
        }
        long totalTimeMs = minutes * 60000L;
        addOrUpdateStanding(username, solves, penalty, totalTimeMs, null);
    }

    private void handleUpdateEntryFromForm() {
        if (selectedContestId == null) {
            Toast.makeText(this, "Select a contest first", Toast.LENGTH_SHORT).show();
            return;
        }
        String username = usernameField.getText().toString().trim();
        if (username.isEmpty()) {
            usernameField.setError("Username required");
            return;
        }
        int solves;
        int penalty;
        int minutes;
        try {
            solves = parseIntOrZero(solveCountField.getText().toString().trim());
            penalty = parseIntOrZero(penaltyField.getText().toString().trim());
            minutes = parseIntOrZero(timeField.getText().toString().trim());
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Solve/Penalty/Time must be numbers", Toast.LENGTH_SHORT).show();
            return;
        }
        long totalTimeMs = minutes * 60000L;
        updateStanding(username, solves, penalty, totalTimeMs, null);
    }

    private void handleDeleteEntryFromForm() {
        if (selectedContestId == null) {
            Toast.makeText(this, "Select a contest first", Toast.LENGTH_SHORT).show();
            return;
        }
        String username = usernameField.getText().toString().trim();
        if (username.isEmpty()) {
            usernameField.setError("Username required");
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle("Delete Entry")
                .setMessage("Delete entry for \"" + username + "\"?")
                .setPositiveButton("Delete", (d, w) -> {
                    progressBar.setVisibility(View.VISIBLE);
                    leaderboardRepository.deleteEntry(selectedContestId, username, new LeaderboardRepository.UpdateCallback() {
                        @Override
                        public void onSuccess() {
                            runOnUiThread(() -> {
                                progressBar.setVisibility(View.GONE);
                                Toast.makeText(ManageLeaderboardActivity.this,
                                        "Entry deleted", Toast.LENGTH_SHORT).show();
                                loadStandings(selectedContestId);
                            });
                        }

                        @Override
                        public void onError(String message) {
                            runOnUiThread(() -> {
                                progressBar.setVisibility(View.GONE);
                                Toast.makeText(ManageLeaderboardActivity.this,
                                        message != null ? message : "Failed to delete entry",
                                        Toast.LENGTH_SHORT).show();
                            });
                        }
                    });
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private int parseIntOrZero(String value) {
        if (value == null || value.isEmpty()) return 0;
        return Integer.parseInt(value);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (executor != null && !executor.isShutdown()) {
            executor.shutdown();
        }
    }
}
