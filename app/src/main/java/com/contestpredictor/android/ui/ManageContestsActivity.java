package com.contestpredictor.android.ui;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.contestpredictor.android.R;
import com.contestpredictor.android.adapter.ContestAdapter;
import com.contestpredictor.android.database.ContestEntity;
import com.contestpredictor.android.repository.ContestRepository;
import com.contestpredictor.android.util.PreferencesManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Activity for admins to view and manage all contests
 */
public class ManageContestsActivity extends AppCompatActivity implements ContestAdapter.OnContestActionListener {

    private RecyclerView contestsRecyclerView;
    private ProgressBar progressBar;
    private FloatingActionButton fabAddContest;
    private ContestAdapter contestAdapter;
    private ContestRepository contestRepository;
    private ExecutorService executor;
    private PreferencesManager preferencesManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_contests);

        preferencesManager = PreferencesManager.getInstance(this);
        if (!preferencesManager.isAdminLoggedIn()) {
            finish();
            return;
        }

        contestRepository = new ContestRepository(this);
        executor = Executors.newSingleThreadExecutor();

        setupToolbar();
        initializeViews();
        setupRecyclerView();
        loadContests();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Manage Contests");
        }
    }

    private void initializeViews() {
        contestsRecyclerView = findViewById(R.id.contestsRecyclerView);
        progressBar = findViewById(R.id.progressBar);
        fabAddContest = findViewById(R.id.fabAddContest);

        fabAddContest.setOnClickListener(v -> {
            startActivity(new android.content.Intent(this, CreateContestActivity.class));
        });
    }

    private void setupRecyclerView() {
        contestAdapter = new ContestAdapter(new ArrayList<>(), this);
        contestsRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        contestsRecyclerView.setAdapter(contestAdapter);
    }

    private void loadContests() {
        progressBar.setVisibility(View.VISIBLE);

        // First, best-effort sync from Firebase -> Room, then load from Room.
        contestRepository.syncContestsFromFirestore(() -> executor.execute(() -> {
            try {
                List<ContestEntity> contests = contestRepository.getAllContestsSync();

                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    if (contests != null && !contests.isEmpty()) {
                        contestAdapter.updateContests(contests);
                    } else {
                        contestAdapter.updateContests(new ArrayList<>());
                        Toast.makeText(this, "No contests found", Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Error loading contests: " + e.getMessage(),
                            Toast.LENGTH_SHORT).show();
                });
            }
        }));
    }

    @Override
    public void onViewContest(ContestEntity contest) {
        // Show contest details
        showContestDetails(contest);
    }

    @Override
    public void onDeleteContest(ContestEntity contest) {
        new AlertDialog.Builder(this)
            .setTitle("Delete Contest")
            .setMessage("Are you sure you want to delete \"" + contest.getContestName() + "\"?")
            .setPositiveButton("Delete", (dialog, which) -> deleteContest(contest))
            .setNegativeButton("Cancel", null)
            .show();
    }

    private void deleteContest(ContestEntity contest) {
        progressBar.setVisibility(View.VISIBLE);
        
        executor.execute(() -> {
            try {
                contestRepository.deleteContestSync(contest);
                
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Contest deleted successfully", Toast.LENGTH_SHORT).show();
                    loadContests(); // Reload list
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    Toast.makeText(this, "Error deleting contest", Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void showContestDetails(ContestEntity contest) {
        String details = "Contest ID: " + contest.getContestId() + "\n" +
                        "Name: " + contest.getContestName() + "\n" +
                        "Duration: " + contest.getDuration() + " minutes\n" +
                        "Max Participants: " + contest.getMaxParticipants() + "\n" +
                        "Status: " + (contest.isPast() ? "Past" : "Upcoming");

        new AlertDialog.Builder(this)
            .setTitle("Contest Details")
            .setMessage(details)
            .setPositiveButton("OK", null)
            .show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadContests(); // Refresh list when returning to this activity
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
