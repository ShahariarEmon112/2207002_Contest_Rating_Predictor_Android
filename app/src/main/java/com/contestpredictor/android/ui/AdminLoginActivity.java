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
import com.contestpredictor.android.model.Admin;
import com.contestpredictor.android.repository.AdminRepository;
import com.contestpredictor.android.util.PreferencesManager;

public class AdminLoginActivity extends AppCompatActivity {
    
    private EditText usernameEditText;
    private EditText passwordEditText;
    private Button loginButton;
    private ProgressBar progressBar;
    private TextView registerLinkText;
    private PreferencesManager preferencesManager;
    private AdminRepository adminRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_login);
        
        preferencesManager = new PreferencesManager(this);
        adminRepository = AdminRepository.getInstance(this);

        // Check if already logged in
        if (preferencesManager.isAdminLoggedIn()) {
            navigateToDashboard();
            return;
        }
        
        initializeViews();
        setupListeners();
    }
    
    private void initializeViews() {
        usernameEditText = findViewById(R.id.usernameEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        loginButton = findViewById(R.id.loginButton);
        progressBar = findViewById(R.id.progressBar);
        registerLinkText = findViewById(R.id.registerLinkText);
        
        // Hide progress bar initially
        progressBar.setVisibility(View.GONE);
    }
    
    private void setupListeners() {
        loginButton.setOnClickListener(v -> attemptLogin());

        registerLinkText.setOnClickListener(v -> {
            Intent intent = new Intent(AdminLoginActivity.this, AdminRegistrationActivity.class);
            startActivity(intent);
        });
    }
    
    private void attemptLogin() {
        String username = usernameEditText.getText().toString().trim();
        String password = passwordEditText.getText().toString().trim();
        
        // Validate input
        if (TextUtils.isEmpty(username)) {
            usernameEditText.setError("Username is required");
            usernameEditText.requestFocus();
            return;
        }
        
        if (TextUtils.isEmpty(password)) {
            passwordEditText.setError("Password is required");
            passwordEditText.requestFocus();
            return;
        }
        
        // Show loading
        showLoading(true);

        // Authenticate using AdminRepository
        adminRepository.authenticate(username, password, new AdminRepository.AuthCallback() {
            @Override
            public void onSuccess(Admin admin) {
                runOnUiThread(() -> {
                    showLoading(false);
                    preferencesManager.setAdminLoggedIn(true);
                    Toast.makeText(AdminLoginActivity.this, "Login successful", Toast.LENGTH_SHORT).show();
                    navigateToDashboard();
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    showLoading(false);
                    Toast.makeText(AdminLoginActivity.this, message, Toast.LENGTH_SHORT).show();
                    passwordEditText.setText("");
                    passwordEditText.requestFocus();
                });
            }
        });
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        loginButton.setEnabled(!show);
        usernameEditText.setEnabled(!show);
        passwordEditText.setEnabled(!show);
    }
    
    private void navigateToDashboard() {
        Intent intent = new Intent(AdminLoginActivity.this, AdminDashboardActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
