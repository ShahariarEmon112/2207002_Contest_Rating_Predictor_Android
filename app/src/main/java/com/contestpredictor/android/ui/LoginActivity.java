package com.contestpredictor.android.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.contestpredictor.android.R;
import com.contestpredictor.android.repository.AdminRepository;
import com.contestpredictor.android.repository.UserRepository;
import com.contestpredictor.android.model.User;
import com.contestpredictor.android.model.Admin;

/**
 * Login Activity for user authentication
 * Supports both regular user and admin login
 */
public class LoginActivity extends AppCompatActivity {

    private EditText usernameEdit;
    private EditText passwordEdit;
    private Button loginButton;
    private Button registerButton;
    private Button adminLoginButton;
    private ProgressBar progressBar;
    private TextView errorText;

    private UserRepository userRepository;
    private AdminRepository adminRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        userRepository = UserRepository.getInstance(this);
        adminRepository = AdminRepository.getInstance(this);

        initViews();
        setupListeners();
    }

    private void initViews() {
        usernameEdit = findViewById(R.id.usernameEdit);
        passwordEdit = findViewById(R.id.passwordEdit);
        loginButton = findViewById(R.id.loginButton);
        registerButton = findViewById(R.id.registerButton);
        adminLoginButton = findViewById(R.id.adminLoginButton);
        progressBar = findViewById(R.id.progressBar);
        errorText = findViewById(R.id.errorText);

        if (progressBar != null) progressBar.setVisibility(View.GONE);
        if (errorText != null) errorText.setVisibility(View.GONE);
    }

    private void setupListeners() {
        loginButton.setOnClickListener(v -> handleLogin());
        registerButton.setOnClickListener(v -> navigateToRegister());
        adminLoginButton.setOnClickListener(v -> navigateToAdminLogin());
    }

    private void handleLogin() {
        String username = usernameEdit.getText().toString().trim();
        String password = passwordEdit.getText().toString();

        if (username.isEmpty() || password.isEmpty()) {
            showError("Please enter both username and password");
            return;
        }

        showLoading(true);

        // First try admin login
        adminRepository.authenticate(username, password, new AdminRepository.AuthCallback() {
            @Override
            public void onSuccess(Admin admin) {
                runOnUiThread(() -> {
                    showLoading(false);
                    navigateToAdminDashboard();
                });
            }

            @Override
            public void onError(String message) {
                // Not an admin, try user login
                userRepository.authenticate(username, password, new UserRepository.AuthCallback() {
                    @Override
                    public void onSuccess(User user) {
                        runOnUiThread(() -> {
                            showLoading(false);
                            navigateToProfile();
                        });
                    }

                    @Override
                    public void onError(String message) {
                        runOnUiThread(() -> {
                            showLoading(false);
                            showError(message);
                        });
                    }
                });
            }
        });
    }

    private void navigateToProfile() {
        Intent intent = new Intent(this, ProfileActivity.class);
        startActivity(intent);
        finish();
    }

    private void navigateToRegister() {
        Intent intent = new Intent(this, RegisterActivity.class);
        startActivity(intent);
    }

    private void navigateToAdminLogin() {
        Intent intent = new Intent(this, AdminLoginActivity.class);
        startActivity(intent);
    }

    private void navigateToAdminDashboard() {
        Intent intent = new Intent(this, AdminDashboardActivity.class);
        startActivity(intent);
        finish();
    }

    private void showError(String message) {
        if (errorText != null) {
            errorText.setText(message);
            errorText.setVisibility(View.VISIBLE);
        } else {
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
        }
    }

    private void showLoading(boolean show) {
        if (progressBar != null) {
            progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        }
        loginButton.setEnabled(!show);
    }
}
