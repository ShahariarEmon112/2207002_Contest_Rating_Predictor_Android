package com.contestpredictor.android.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.*;
import com.contestpredictor.android.repository.LeaderboardRepository;
import com.contestpredictor.android.repository.UserRepository;
import com.contestpredictor.android.ui.adapter.LeaderboardContestAdapter;
import com.contestpredictor.android.ui.adapter.LeaderboardEntryAdapter;
import com.contestpredictor.android.ui.adapter.CombinedLeaderboardAdapter;
import com.contestpredictor.android.util.PreferencesManager;
import com.google.android.material.tabs.TabLayout;

import java.util.List;

/**
 * User Leaderboard Activity
 * Shows available contests, registered contests, and combined leaderboard
 */
public class UserLeaderboardActivity extends AppCompatActivity 
        implements LeaderboardContestAdapter.OnContestClickListener {

    private TabLayout tabLayout;
    private RecyclerView recyclerView;
    private TextView titleText;
    private Button backButton;
    private Button registerButton;
    private Button unregisterButton;
    private ProgressBar progressBar;
    private TextView emptyText;
    private Spinner contestSpinner;

    private LeaderboardRepository leaderboardRepository;
    private UserRepository userRepository;
    private PreferencesManager preferencesManager;

    private LeaderboardContestAdapter contestAdapter;
    private LeaderboardEntryAdapter entryAdapter;
    private CombinedLeaderboardAdapter combinedAdapter;

    private LeaderboardContest selectedContest;
    private String currentUsername;
    private int currentTab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_leaderboard);

        leaderboardRepository = LeaderboardRepository.getInstance(this);
        userRepository = UserRepository.getInstance(this);
        preferencesManager = PreferencesManager.getInstance(this);

        User user = userRepository.getCurrentUser();
        if (user != null) {
            currentUsername = user.getUsername();
        } else {
            currentUsername = preferencesManager.getUserHandle();
        }

        initViews();
        setupListeners();

        if (currentUsername == null || currentUsername.trim().isEmpty()) {
            Toast.makeText(this, "Please login to register contests", Toast.LENGTH_LONG).show();
            registerButton.setEnabled(false);
            unregisterButton.setEnabled(false);
        }
        loadAvailableContests();
    }

    private void initViews() {
        tabLayout = findViewById(R.id.tabLayout);
        recyclerView = findViewById(R.id.recyclerView);
        titleText = findViewById(R.id.titleText);
        backButton = findViewById(R.id.backButton);
        registerButton = findViewById(R.id.registerButton);
        unregisterButton = findViewById(R.id.unregisterButton);
        progressBar = findViewById(R.id.progressBar);
        emptyText = findViewById(R.id.emptyText);
        contestSpinner = findViewById(R.id.contestSpinner);

        // Setup tabs
        tabLayout.addTab(tabLayout.newTab().setText("Available"));
        tabLayout.addTab(tabLayout.newTab().setText("My Contests"));
        tabLayout.addTab(tabLayout.newTab().setText("Standings"));
        tabLayout.addTab(tabLayout.newTab().setText("Overall"));

        // Setup adapters
        contestAdapter = new LeaderboardContestAdapter(this);
        entryAdapter = new LeaderboardEntryAdapter();
        combinedAdapter = new CombinedLeaderboardAdapter();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Hide registration buttons initially
        registerButton.setVisibility(View.GONE);
        unregisterButton.setVisibility(View.GONE);
        contestSpinner.setVisibility(View.GONE);
    }

    private void setupListeners() {
        backButton.setOnClickListener(v -> finish());

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentTab = tab.getPosition();
                switch (currentTab) {
                    case 0:
                        loadAvailableContests();
                        break;
                    case 1:
                        loadRegisteredContests();
                        break;
                    case 2:
                        loadContestStandingsTab();
                        break;
                    case 3:
                        loadCombinedLeaderboard();
                        break;
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {}

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                currentTab = tab.getPosition();
                switch (currentTab) {
                    case 0:
                        loadAvailableContests();
                        break;
                    case 1:
                        loadRegisteredContests();
                        break;
                    case 2:
                        loadContestStandingsTab();
                        break;
                    case 3:
                        loadCombinedLeaderboard();
                        break;
                }
            }
        });

        registerButton.setOnClickListener(v -> handleRegister());
        unregisterButton.setOnClickListener(v -> handleUnregister());
    }

    private void loadAvailableContests() {
        showLoading(true);
        titleText.setText("Available Contests");
        registerButton.setVisibility(View.VISIBLE);
        unregisterButton.setVisibility(View.GONE);
        contestSpinner.setVisibility(View.GONE);

        leaderboardRepository.syncFromFirestore(() -> leaderboardRepository.getAllContests(contests -> {
            runOnUiThread(() -> {
                showLoading(false);
                if (contests.isEmpty()) {
                    showEmpty("No contests available");
                } else {
                    hideEmpty();
                    recyclerView.setAdapter(contestAdapter);
                    contestAdapter.setContests(contests);
                }
            });
        }));
    }

    private void loadRegisteredContests() {
        showLoading(true);
        titleText.setText("My Registered Contests");
        registerButton.setVisibility(View.GONE);
        unregisterButton.setVisibility(View.VISIBLE);
        contestSpinner.setVisibility(View.GONE);

        leaderboardRepository.syncFromFirestore(() -> leaderboardRepository.getRegisteredContests(currentUsername, contests -> {
            runOnUiThread(() -> {
                showLoading(false);
                if (contests.isEmpty()) {
                    showEmpty("You haven't registered for any contests");
                } else {
                    hideEmpty();
                    recyclerView.setAdapter(contestAdapter);
                    contestAdapter.setContests(contests);
                }
            });
        }));
    }

    private void loadContestStandingsTab() {
        showLoading(true);
        titleText.setText("Contest Standings");
        registerButton.setVisibility(View.GONE);
        unregisterButton.setVisibility(View.GONE);
        contestSpinner.setVisibility(View.VISIBLE);

        leaderboardRepository.getRegisteredContests(currentUsername, contests -> {
            runOnUiThread(() -> {
                showLoading(false);
                if (contests.isEmpty()) {
                    showEmpty("Register for contests to view standings");
                    contestSpinner.setVisibility(View.GONE);
                } else {
                    hideEmpty();
                    setupContestSpinner(contests);
                }
            });
        });
    }

    private void setupContestSpinner(List<LeaderboardContest> contests) {
        String[] contestNames = new String[contests.size()];
        for (int i = 0; i < contests.size(); i++) {
            contestNames[i] = contests.get(i).getContestName();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, contestNames);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        contestSpinner.setAdapter(adapter);

        contestSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                loadContestStandings(contests.get(position).getContestId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Load first contest standings
        if (!contests.isEmpty()) {
            loadContestStandings(contests.get(0).getContestId());
        }
    }

    private void loadContestStandings(String contestId) {
        showLoading(true);
        leaderboardRepository.getContestStandings(contestId, entries -> {
            runOnUiThread(() -> {
                showLoading(false);
                if (entries.isEmpty()) {
                    showEmpty("No standings available for this contest");
                } else {
                    hideEmpty();
                    recyclerView.setAdapter(entryAdapter);
                    entryAdapter.setEntries(entries);
                }
            });
        });
    }

    private void loadCombinedLeaderboard() {
        showLoading(true);
        titleText.setText("Overall Leaderboard");
        registerButton.setVisibility(View.GONE);
        unregisterButton.setVisibility(View.GONE);
        contestSpinner.setVisibility(View.GONE);

        leaderboardRepository.getCombinedLeaderboard(entries -> {
            runOnUiThread(() -> {
                showLoading(false);
                if (entries.isEmpty()) {
                    showEmpty("No leaderboard data available");
                } else {
                    hideEmpty();
                    recyclerView.setAdapter(combinedAdapter);
                    combinedAdapter.setEntries(entries);
                }
            });
        });
    }

    @Override
    public void onContestClick(LeaderboardContest contest) {
        selectedContest = contest;
        showContestDetails(contest);
    }

    private void showContestDetails(LeaderboardContest contest) {
        StringBuilder details = new StringBuilder();
        details.append("Description: ").append(contest.getDescription()).append("\n\n");
        details.append("Problems: ").append(contest.getMaxProblems()).append("\n\n");
        details.append("Status: ").append(contest.isActive() ? "Active" : "Inactive").append("\n\n");
        details.append("Finalized: ").append(contest.isStandingsFinalized() ? "Yes" : "No");

        new AlertDialog.Builder(this)
                .setTitle(contest.getContestName())
                .setMessage(details.toString())
                .setPositiveButton("OK", null)
                .show();
    }

    private void handleRegister() {
        if (currentUsername == null || currentUsername.trim().isEmpty()) {
            Toast.makeText(this, "Please login first", Toast.LENGTH_SHORT).show();
            return;
        }
        if (selectedContest == null) {
            Toast.makeText(this, "Please select a contest first", Toast.LENGTH_SHORT).show();
            return;
        }

        leaderboardRepository.registerUser(selectedContest.getContestId(), currentUsername, 
                new LeaderboardRepository.UpdateCallback() {
            @Override
            public void onSuccess() {
                runOnUiThread(() -> {
                    Toast.makeText(UserLeaderboardActivity.this, 
                            "Registered for " + selectedContest.getContestName(), 
                            Toast.LENGTH_SHORT).show();
                    loadAvailableContests();
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    Toast.makeText(UserLeaderboardActivity.this, message, Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void handleUnregister() {
        if (currentUsername == null || currentUsername.trim().isEmpty()) {
            Toast.makeText(this, "Please login first", Toast.LENGTH_SHORT).show();
            return;
        }
        if (selectedContest == null) {
            Toast.makeText(this, "Please select a contest first", Toast.LENGTH_SHORT).show();
            return;
        }

        leaderboardRepository.unregisterUser(selectedContest.getContestId(), currentUsername,
                new LeaderboardRepository.UpdateCallback() {
            @Override
            public void onSuccess() {
                runOnUiThread(() -> {
                    Toast.makeText(UserLeaderboardActivity.this,
                            "Unregistered from " + selectedContest.getContestName(),
                            Toast.LENGTH_SHORT).show();
                    loadRegisteredContests();
                });
            }
        });
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    private void showEmpty(String message) {
        emptyText.setText(message);
        emptyText.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.GONE);
    }

    private void hideEmpty() {
        emptyText.setVisibility(View.GONE);
        recyclerView.setVisibility(View.VISIBLE);
    }
}
