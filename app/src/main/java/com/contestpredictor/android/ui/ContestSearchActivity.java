package com.contestpredictor.android.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.*;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.Contest;
import com.contestpredictor.android.model.User;
import com.contestpredictor.android.repository.UserRepository;
import com.contestpredictor.android.ui.adapter.ContestAdapter;

import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Activity for searching and browsing contests
 */
public class ContestSearchActivity extends AppCompatActivity implements ContestAdapter.OnContestClickListener {

    private EditText searchEdit;
    private Spinner filterSpinner;
    private Button searchButton;
    private Button clearButton;
    private RecyclerView contestsRecyclerView;
    private TextView resultsCountText;
    private TextView usernameText;
    private Button backButton;

    private ContestAdapter adapter;
    private List<Contest> allContests;
    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contest_search);

        userRepository = UserRepository.getInstance(this);

        initViews();
        setupListeners();
        loadSampleContests();
        displayContests(allContests);
    }

    private void initViews() {
        searchEdit = findViewById(R.id.searchEdit);
        filterSpinner = findViewById(R.id.filterSpinner);
        searchButton = findViewById(R.id.searchButton);
        clearButton = findViewById(R.id.clearButton);
        contestsRecyclerView = findViewById(R.id.contestsRecyclerView);
        resultsCountText = findViewById(R.id.resultsCountText);
        usernameText = findViewById(R.id.usernameText);
        backButton = findViewById(R.id.backButton);

        // Setup filter spinner
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item,
                new String[]{"All Contests", "Past Contests", "Upcoming Contests"});
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        filterSpinner.setAdapter(spinnerAdapter);

        // Setup RecyclerView
        adapter = new ContestAdapter(this);
        contestsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        contestsRecyclerView.setAdapter(adapter);

        // Display username
        User user = userRepository.getCurrentUser();
        if (user != null) {
            usernameText.setText(user.getUsername());
        }
    }

    private void setupListeners() {
        searchButton.setOnClickListener(v -> handleSearch());
        clearButton.setOnClickListener(v -> handleClear());
        backButton.setOnClickListener(v -> finish());

        filterSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                handleSearch();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        searchEdit.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handleSearch();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void loadSampleContests() {
        allContests = new ArrayList<>();
        long now = System.currentTimeMillis();

        // Past contests
        allContests.add(new Contest("CF001", "Codeforces Round #900", 
                now - 86400000 * 30, 120, true));
        allContests.add(new Contest("CF002", "Codeforces Round #901", 
                now - 86400000 * 25, 150, true));
        allContests.add(new Contest("AC001", "AtCoder Beginner Contest 320", 
                now - 86400000 * 20, 100, true));
        allContests.add(new Contest("CF003", "Educational Codeforces Round 155", 
                now - 86400000 * 15, 120, true));
        allContests.add(new Contest("AC002", "AtCoder Regular Contest 165", 
                now - 86400000 * 10, 120, true));

        // Upcoming contests
        allContests.add(new Contest("CF004", "Codeforces Round #902", 
                now + 86400000 * 2, 120, false));
        allContests.add(new Contest("AC003", "AtCoder Beginner Contest 321", 
                now + 86400000 * 5, 100, false));
        allContests.add(new Contest("CF005", "Codeforces Global Round 25", 
                now + 86400000 * 7, 180, false));
        allContests.add(new Contest("KUET001", "KUET Intra Programming Contest", 
                now + 86400000 * 14, 300, false));
        allContests.add(new Contest("AC004", "AtCoder Grand Contest 60", 
                now + 86400000 * 21, 180, false));

        // Add sample participants to past contests
        for (Contest contest : allContests) {
            if (contest.isPast()) {
                for (int i = 1; i <= 5; i++) {
                    contest.addParticipant(new com.contestpredictor.android.model.Participant(
                            "user00" + i, 1200 + i * 50, 10 - i, i * 20, i));
                }
            }
        }
    }

    private void handleSearch() {
        String query = searchEdit.getText().toString().trim().toLowerCase();
        String filter = (String) filterSpinner.getSelectedItem();

        List<Contest> filtered = new ArrayList<>();

        for (Contest contest : allContests) {
            // Apply text filter
            boolean matchesQuery = query.isEmpty() ||
                    contest.getContestName().toLowerCase().contains(query) ||
                    contest.getContestId().toLowerCase().contains(query);

            // Apply type filter
            boolean matchesFilter = true;
            if ("Past Contests".equals(filter)) {
                matchesFilter = contest.isPast();
            } else if ("Upcoming Contests".equals(filter)) {
                matchesFilter = !contest.isPast();
            }

            if (matchesQuery && matchesFilter) {
                filtered.add(contest);
            }
        }

        displayContests(filtered);
    }

    private void handleClear() {
        searchEdit.setText("");
        filterSpinner.setSelection(0);
        displayContests(allContests);
    }

    private void displayContests(List<Contest> contests) {
        adapter.setContests(contests);
        resultsCountText.setText(contests.size() + " contest(s) found");
    }

    @Override
    public void onContestClick(Contest contest) {
        showContestDetails(contest);
    }

    private void showContestDetails(Contest contest) {
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault());

        StringBuilder details = new StringBuilder();
        details.append("Contest ID: ").append(contest.getContestId()).append("\n\n");
        details.append("Date: ").append(sdf.format(new Date(contest.getDateTime()))).append("\n\n");
        details.append("Duration: ").append(contest.getDuration()).append(" minutes\n\n");
        details.append("Status: ").append(contest.isPast() ? "Completed" : "Upcoming").append("\n\n");
        details.append("Participants: ").append(contest.getParticipants().size());

        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle(contest.getContestName())
                .setMessage(details.toString())
                .setPositiveButton("OK", null);

        if (contest.isPast() && !contest.getParticipants().isEmpty()) {
            builder.setNeutralButton("View Standings", (dialog, which) -> {
                showStandings(contest);
            });
        } else if (!contest.isPast()) {
            builder.setNeutralButton("Register", (dialog, which) -> {
                Toast.makeText(this, "Registered for " + contest.getContestName(), 
                        Toast.LENGTH_SHORT).show();
            });
        }

        builder.show();
    }

    private void showStandings(Contest contest) {
        StringBuilder standings = new StringBuilder();
        standings.append("🏆 Contest Standings\n\n");
        standings.append(String.format("%-6s %-12s %-8s %-8s\n", "Rank", "User", "Solved", "Penalty"));
        standings.append("─────────────────────────────────\n");

        for (com.contestpredictor.android.model.Participant p : contest.getParticipants()) {
            standings.append(String.format("%-6d %-12s %-8d %-8d\n",
                    p.getRank(), p.getUsername(), p.getProblemsSolved(), p.getTotalPenalty()));
        }

        new AlertDialog.Builder(this)
                .setTitle(contest.getContestName() + " - Standings")
                .setMessage(standings.toString())
                .setPositiveButton("Close", null)
                .show();
    }
}
