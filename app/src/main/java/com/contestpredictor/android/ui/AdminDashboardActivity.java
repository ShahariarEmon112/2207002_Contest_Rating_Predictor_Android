package com.contestpredictor.android.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.contestpredictor.android.R;
import com.contestpredictor.android.util.PreferencesManager;
import com.contestpredictor.android.viewmodel.RatingViewModel;
import com.contestpredictor.android.viewmodel.RatingViewModelFactory;

public class AdminDashboardActivity extends AppCompatActivity {
    
    private TextView welcomeTextView;
    private TextView statsTextView;
    private Button createContestButton;
    private Button manageContestsButton;
    private Button manageLeaderboardButton;
    private Button viewContestantsButton;
    private Button clearDataButton;
    private Button logoutButton;
    private Button backToMainButton;
    
    private PreferencesManager preferencesManager;
    private RatingViewModel viewModel;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        preferencesManager = new PreferencesManager(this);
        
        // Check if admin is logged in
        if (!preferencesManager.isAdminLoggedIn()) {
            redirectToLogin();
            return;
        }
        
        setContentView(R.layout.activity_admin_dashboard);
        
        initializeViews();
        setupViewModel();
        setupListeners();
        loadStatistics();
    }
    
    private void initializeViews() {
        welcomeTextView = findViewById(R.id.welcomeTextView);
        statsTextView = findViewById(R.id.statsTextView);
        createContestButton = findViewById(R.id.createContestButton);
        manageContestsButton = findViewById(R.id.manageContestsButton);
        manageLeaderboardButton = findViewById(R.id.manageLeaderboardButton);
        viewContestantsButton = findViewById(R.id.viewContestantsButton);
        clearDataButton = findViewById(R.id.clearDataButton);
        logoutButton = findViewById(R.id.logoutButton);
        backToMainButton = findViewById(R.id.backToMainButton);
        
        welcomeTextView.setText("Welcome, Admin!");
    }
    
    private void setupViewModel() {
        RatingViewModelFactory factory = new RatingViewModelFactory(getApplication());
        viewModel = new ViewModelProvider(this, factory).get(RatingViewModel.class);
    }
    
    private void setupListeners() {
        createContestButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToCreateContest();
            }
        });

        manageContestsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToManageContests();
            }
        });

        manageLeaderboardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToManageLeaderboard();
            }
        });

        viewContestantsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToContestants();
            }
        });
        
        clearDataButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showClearDataDialog();
            }
        });
        
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logout();
            }
        });
        
        backToMainButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                navigateToMain();
            }
        });
    }
    
    private void loadStatistics() {
        viewModel.getAllContestants().observe(this, contestants -> {
            if (contestants != null) {
                int totalContestants = contestants.size();
                
                int totalRating = 0;
                int maxRating = 0;
                int minRating = Integer.MAX_VALUE;
                
                for (int i = 0; i < contestants.size(); i++) {
                    int rating = contestants.get(i).getOldRating();
                    totalRating += rating;
                    maxRating = Math.max(maxRating, rating);
                    if (rating > 0) {
                        minRating = Math.min(minRating, rating);
                    }
                }
                
                double avgRating = totalContestants > 0 ? (double) totalRating / totalContestants : 0;
                
                StringBuilder stats = new StringBuilder();
                stats.append("Total Contestants: ").append(totalContestants).append("\n\n");
                stats.append("Average Rating: ").append(String.format("%.0f", avgRating)).append("\n\n");
                stats.append("Highest Rating: ").append(maxRating).append("\n\n");
                stats.append("Lowest Rating: ").append(minRating == Integer.MAX_VALUE ? 0 : minRating);
                
                statsTextView.setText(stats.toString());
            }
        });
    }
    
    private void navigateToContestants() {
        Intent intent = new Intent(AdminDashboardActivity.this, RatingPredictorActivity.class);
        startActivity(intent);
    }

    private void navigateToCreateContest() {
        Intent intent = new Intent(AdminDashboardActivity.this, CreateContestActivity.class);
        startActivity(intent);
    }

    private void navigateToManageContests() {
        Intent intent = new Intent(AdminDashboardActivity.this, ManageContestsActivity.class);
        startActivity(intent);
    }

    private void navigateToManageLeaderboard() {
        Intent intent = new Intent(AdminDashboardActivity.this, ManageLeaderboardActivity.class);
        startActivity(intent);
    }
    
    private void navigateToMain() {
        Intent intent = new Intent(AdminDashboardActivity.this, RatingPredictorActivity.class);
        startActivity(intent);
    }
    
    private void showClearDataDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Clear All Data")
                .setMessage("Are you sure you want to delete all contestant data? This action cannot be undone.")
                .setPositiveButton("Delete", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialog, int which) {
                        clearAllData();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
    
    private void clearAllData() {
        viewModel.deleteAllContestants();
        Toast.makeText(this, "All data cleared successfully", Toast.LENGTH_SHORT).show();
        loadStatistics();
    }
    
    private void logout() {
        preferencesManager.setAdminLoggedIn(false);
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
        redirectToLogin();
    }
    
    private void redirectToLogin() {
        Intent intent = new Intent(AdminDashboardActivity.this, AdminLoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
