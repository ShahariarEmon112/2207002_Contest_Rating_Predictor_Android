package com.contestpredictor.android.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.contestpredictor.android.R;
import com.contestpredictor.android.ui.adapter.ContestantAdapter;
import com.contestpredictor.android.viewmodel.RatingViewModel;

/**
 * Main Activity for Rating Predictor
 * Displays contestants and allows editing of contest data
 */
public class RatingPredictorActivity extends AppCompatActivity {
    
    private RatingViewModel viewModel;
    private ContestantAdapter adapter;
    
    // UI Components
    private EditText limitEdit;
    private Button fetchButton;
    private Button predictButton;
    private Button clearButton;
    private TextView statusText;
    private ProgressBar progressBar;
    private RecyclerView recyclerView;
    private SwipeRefreshLayout swipeRefresh;
    
    // Statistics
    private TextView totalContestantsText;
    private TextView avgDeltaText;
    private TextView maxGainText;
    private TextView maxLossText;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rating_predictor);
        
        // Initialize ViewModel
        viewModel = new ViewModelProvider(this).get(RatingViewModel.class);
        
        // Initialize views
        initViews();
        
        // Setup RecyclerView
        setupRecyclerView();
        
        // Setup observers
        setupObservers();
        
        // Setup button listeners
        setupListeners();
    }
    
    private void initViews() {
        limitEdit = findViewById(R.id.limitEdit);
        fetchButton = findViewById(R.id.fetchButton);
        predictButton = findViewById(R.id.predictButton);
        clearButton = findViewById(R.id.clearButton);
        statusText = findViewById(R.id.statusText);
        progressBar = findViewById(R.id.progressBar);
        recyclerView = findViewById(R.id.recyclerView);
        swipeRefresh = findViewById(R.id.swipeRefresh);
        
        totalContestantsText = findViewById(R.id.totalContestantsText);
        avgDeltaText = findViewById(R.id.avgDeltaText);
        maxGainText = findViewById(R.id.maxGainText);
        maxLossText = findViewById(R.id.maxLossText);
        
        limitEdit.setText("100");
    }
    
    private void setupRecyclerView() {
        adapter = new ContestantAdapter((position, problemsSolved, penalty) -> {
            // Debounce rapid changes
            recyclerView.postDelayed(() -> {
                viewModel.updateContestant(position, problemsSolved, penalty);
            }, 500);
        });
        
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);
    }
    
    private void setupObservers() {
        // Observe contestants
        viewModel.getContestants().observe(this, contestants -> {
            adapter.setContestants(contestants);
        });
        
        // Observe status message
        viewModel.getStatusMessage().observe(this, status -> {
            statusText.setText(status);
        });
        
        // Observe loading state
        viewModel.getIsLoading().observe(this, isLoading -> {
            progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
            fetchButton.setEnabled(!isLoading);
            swipeRefresh.setRefreshing(isLoading);
        });
        
        // Observe statistics
        viewModel.getStatistics().observe(this, stats -> {
            totalContestantsText.setText(String.valueOf(stats.totalContestants));
            avgDeltaText.setText(String.format("%+.1f", stats.avgDelta));
            maxGainText.setText("+" + stats.maxGain);
            maxLossText.setText(String.valueOf(stats.maxLoss));
        });
    }
    
    private void setupListeners() {
        fetchButton.setOnClickListener(v -> handleFetchContestants());
        
        predictButton.setOnClickListener(v -> {
            viewModel.recalculateRankingsAndRatings();
            Toast.makeText(this, "Ratings recalculated", Toast.LENGTH_SHORT).show();
        });
        
        clearButton.setOnClickListener(v -> {
            viewModel.clearContestants();
            Toast.makeText(this, "Data cleared", Toast.LENGTH_SHORT).show();
        });
        
        swipeRefresh.setOnRefreshListener(() -> {
            handleFetchContestants();
        });
    }
    
    private void handleFetchContestants() {
        try {
            int limit = Integer.parseInt(limitEdit.getText().toString());
            
            if (limit <= 0 || limit > 1000) {
                Toast.makeText(this, "Please enter a number between 1 and 1000", 
                        Toast.LENGTH_SHORT).show();
                return;
            }
            
            viewModel.fetchContestants(limit);
            
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter a valid number", Toast.LENGTH_SHORT).show();
        }
    }
    
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Add admin option to menu
        menu.add(0, 1, 0, "Admin Panel").setShowAsAction(MenuItem.SHOW_AS_ACTION_NEVER);
        return true;
    }
    
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == 1) {
            // Navigate to admin login
            Intent intent = new Intent(this, AdminLoginActivity.class);
            startActivity(intent);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
