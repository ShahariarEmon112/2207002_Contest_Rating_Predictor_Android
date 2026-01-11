package com.contestpredictor.android.ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.User;
import com.contestpredictor.android.repository.UserRepository;

/**
 * Profile Activity showing user statistics and navigation options
 */
public class ProfileActivity extends AppCompatActivity {

    private TextView fullNameText;
    private TextView usernameText;
    private TextView ratingText;
    private TextView ratingColorText;
    private TextView contestsText;
    private TextView maxRatingText;

    private Button predictorButton;
    private Button searchContestButton;
    private Button leaderboardButton;
    private Button logoutButton;

    private UserRepository userRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        userRepository = UserRepository.getInstance(this);

        // Check if user is logged in
        if (userRepository.getCurrentUser() == null) {
            navigateToLogin();
            return;
        }

        initViews();
        setupListeners();
        loadProfile();
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadProfile();
    }

    private void initViews() {
        fullNameText = findViewById(R.id.fullNameText);
        usernameText = findViewById(R.id.usernameText);
        ratingText = findViewById(R.id.ratingText);
        ratingColorText = findViewById(R.id.ratingColorText);
        contestsText = findViewById(R.id.contestsText);
        maxRatingText = findViewById(R.id.maxRatingText);

        predictorButton = findViewById(R.id.predictorButton);
        searchContestButton = findViewById(R.id.searchContestButton);
        leaderboardButton = findViewById(R.id.leaderboardButton);
        logoutButton = findViewById(R.id.logoutButton);
    }

    private void setupListeners() {
        predictorButton.setOnClickListener(v -> navigateToPredictor());
        searchContestButton.setOnClickListener(v -> navigateToContestSearch());
        leaderboardButton.setOnClickListener(v -> navigateToLeaderboard());
        logoutButton.setOnClickListener(v -> handleLogout());
    }

    private void loadProfile() {
        User user = userRepository.getCurrentUser();
        if (user == null) {
            navigateToLogin();
            return;
        }

        fullNameText.setText(user.getFullName());
        usernameText.setText("@" + user.getUsername());

        int rating = user.getCurrentRating();
        ratingText.setText(String.valueOf(rating));

        String colorName = User.getRatingColorName(rating);
        String colorHex = User.getRatingColorHex(rating);
        ratingColorText.setText(colorName);
        try {
            ratingColorText.setTextColor(Color.parseColor(colorHex));
        } catch (Exception e) {
            ratingColorText.setTextColor(Color.GRAY);
        }

        contestsText.setText(String.valueOf(user.getContestsParticipated()));
        maxRatingText.setText(String.valueOf(user.getMaxRating()));
    }

    private void navigateToPredictor() {
        Intent intent = new Intent(this, RatingPredictorActivity.class);
        startActivity(intent);
    }

    private void navigateToContestSearch() {
        Intent intent = new Intent(this, ContestSearchActivity.class);
        startActivity(intent);
    }

    private void navigateToLeaderboard() {
        Intent intent = new Intent(this, UserLeaderboardActivity.class);
        startActivity(intent);
    }

    private void handleLogout() {
        userRepository.logout();
        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
        navigateToLogin();
    }

    private void navigateToLogin() {
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
