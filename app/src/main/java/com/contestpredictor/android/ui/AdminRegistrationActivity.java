package com.contestpredictor.android.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.contestpredictor.android.R;
import com.contestpredictor.android.repository.AdminRepository;
import com.contestpredictor.android.model.Admin;
import com.contestpredictor.android.util.PreferencesManager;

/**
 * Activity for registering new admin accounts
 */
public class AdminRegistrationActivity extends AppCompatActivity {

    private EditText usernameEditText;
    private EditText passwordEditText;
    private EditText confirmPasswordEditText;
    private EditText fullNameEditText;
    private Button registerButton;
    private ProgressBar progressBar;
    private TextView backToLoginText;

    private AdminRepository adminRepository;
    private PreferencesManager preferencesManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_registration);

        adminRepository = AdminRepository.getInstance(this);
        preferencesManager = new PreferencesManager(this);

        initializeViews();
        setupListeners();
    }

    private void initializeViews() {
        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        confirmPasswordEditText = findViewById(R.id.confirmPasswordEditText);
        fullNameEditText = findViewById(R.id.fullNameEditText);
        registerButton = findViewById(R.id.registerButton);
        progressBar = findViewById(R.id.progressBar);
        backToLoginText = findViewById(R.id.backToLoginText);

        progressBar.setVisibility(View.GONE);
    }

    private void setupListeners() {
        registerButton.setOnClickListener(v -> attemptRegistration());
        backToLoginText.setOnClickListener(v -> finish());
    }

    private void attemptRegistration() {
        // Get input values
        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        String confirmPassword = confirmPasswordEditText.getText().toString().trim();
        String fullName = fullNameEditText.getText().toString().trim();

        // Validate input
        if (TextUtils.isEmpty(username)) {
            usernameEditText.setError("Username is required");
            usernameEditText.requestFocus();
            return;
        }

        if (username.length() < 3) {
            usernameEditText.setError("Username must be at least 3 characters");
            usernameEditText.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(password)) {
            passwordEditText.setError("Password is required");
            passwordEditText.requestFocus();
            return;
        }

        if (password.length() < 6) {
            passwordEditText.setError("Password must be at least 6 characters");
            passwordEditText.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(confirmPassword)) {
            confirmPasswordEditText.setError("Please confirm password");
            confirmPasswordEditText.requestFocus();
            return;
        }

        if (!password.equals(confirmPassword)) {
            confirmPasswordEditText.setError("Passwords do not match");
            confirmPasswordEditText.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(fullName)) {
            fullNameEditText.setError("Full name is required");
            fullNameEditText.requestFocus();
            return;
        }

        // Show progress
        showLoading(true);

        // Register admin
        adminRepository.registerAdmin(username, password, fullName, new AdminRepository.AuthCallback() {
            @Override
            public void onSuccess(Admin admin) {
                runOnUiThread(() -> {
                    showLoading(false);
                    Toast.makeText(AdminRegistrationActivity.this,
                        "Admin account created successfully!", Toast.LENGTH_LONG).show();

                    // Set admin as logged in
                    preferencesManager.setAdminLoggedIn(true);

                    // Navigate to admin dashboard
                    Intent intent = new Intent(AdminRegistrationActivity.this, AdminDashboardActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    showLoading(false);
                    Toast.makeText(AdminRegistrationActivity.this,
                        "Registration failed: " + message, Toast.LENGTH_LONG).show();
                });
            }
        });
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        registerButton.setEnabled(!show);
        usernameEditText.setEnabled(!show);
        passwordEditText.setEnabled(!show);
        confirmPasswordEditText.setEnabled(!show);
        fullNameEditText.setEnabled(!show);
    }
}

