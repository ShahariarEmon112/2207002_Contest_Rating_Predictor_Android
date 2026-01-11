package com.contestpredictor.android.ui;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.contestpredictor.android.R;
import com.contestpredictor.android.model.Contest;
import com.contestpredictor.android.repository.ContestRepository;
import com.contestpredictor.android.util.PreferencesManager;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/**
 * Activity for admins to create new contests
 */
public class CreateContestActivity extends AppCompatActivity {

    private EditText contestIdEditText;
    private EditText contestNameEditText;
    private EditText dateTimeEditText;
    private EditText durationEditText;
    private EditText maxParticipantsEditText;
    private Button createButton;
    private Button clearButton;
    private ProgressBar progressBar;

    private PreferencesManager preferencesManager;
    private ContestRepository contestRepository;
    private long selectedDateTime = 0;
    private Calendar calendar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_contest);

        // Check admin authentication
        preferencesManager = PreferencesManager.getInstance(this);
        if (!preferencesManager.isAdminLoggedIn()) {
            finish();
            return;
        }

        contestRepository = new ContestRepository(this);
        calendar = Calendar.getInstance();

        setupToolbar();
        initializeViews();
        setupListeners();
    }

    private void setupToolbar() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setTitle("Create Contest");
        }
    }

    private void initializeViews() {
        contestIdEditText = findViewById(R.id.contestIdEditText);
        contestNameEditText = findViewById(R.id.contestNameEditText);
        dateTimeEditText = findViewById(R.id.dateTimeEditText);
        durationEditText = findViewById(R.id.durationEditText);
        maxParticipantsEditText = findViewById(R.id.maxParticipantsEditText);
        createButton = findViewById(R.id.createButton);
        clearButton = findViewById(R.id.clearButton);
        progressBar = findViewById(R.id.progressBar);

        // Set default values
        maxParticipantsEditText.setText("1000");
        progressBar.setVisibility(View.GONE);
    }

    private void setupListeners() {
        dateTimeEditText.setOnClickListener(v -> showDateTimePicker());
        createButton.setOnClickListener(v -> attemptCreateContest());
        clearButton.setOnClickListener(v -> clearForm());
    }

    private void showDateTimePicker() {
        // Show date picker first
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(Calendar.YEAR, year);
                    calendar.set(Calendar.MONTH, month);
                    calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                    
                    // Then show time picker
                    TimePickerDialog timePickerDialog = new TimePickerDialog(
                            this,
                            (timeView, hourOfDay, minute) -> {
                                calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                                calendar.set(Calendar.MINUTE, minute);
                                calendar.set(Calendar.SECOND, 0);
                                
                                selectedDateTime = calendar.getTimeInMillis();
                                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
                                dateTimeEditText.setText(sdf.format(calendar.getTime()));
                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            true
                    );
                    timePickerDialog.show();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void attemptCreateContest() {
        // Get input values
        String contestId = contestIdEditText.getText().toString().trim();
        String contestName = contestNameEditText.getText().toString().trim();
        String durationStr = durationEditText.getText().toString().trim();
        String maxParticipantsStr = maxParticipantsEditText.getText().toString().trim();

        // Validate inputs
        if (TextUtils.isEmpty(contestId)) {
            contestIdEditText.setError("Contest ID is required");
            contestIdEditText.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(contestName)) {
            contestNameEditText.setError("Contest name is required");
            contestNameEditText.requestFocus();
            return;
        }

        if (selectedDateTime == 0) {
            Toast.makeText(this, "Please select date and time", Toast.LENGTH_SHORT).show();
            return;
        }

        if (TextUtils.isEmpty(durationStr)) {
            durationEditText.setError("Duration is required");
            durationEditText.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(maxParticipantsStr)) {
            maxParticipantsEditText.setError("Max participants is required");
            maxParticipantsEditText.requestFocus();
            return;
        }

        int duration;
        int maxParticipants;
        
        try {
            duration = Integer.parseInt(durationStr);
            maxParticipants = Integer.parseInt(maxParticipantsStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Duration and Max Participants must be numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        if (duration <= 0) {
            durationEditText.setError("Duration must be positive");
            durationEditText.requestFocus();
            return;
        }

        if (maxParticipants <= 0) {
            maxParticipantsEditText.setError("Max participants must be positive");
            maxParticipantsEditText.requestFocus();
            return;
        }

        // Show loading
        showLoading(true);

        // Create contest
        boolean isPast = selectedDateTime < System.currentTimeMillis();
        String adminUsername = "admin"; // Get from preference or admin repository
        
        Contest contest = new Contest(contestId, contestName, selectedDateTime, duration, isPast, adminUsername, maxParticipants);

        // Save to database (you'll need to implement this in ContestRepository)
        saveContest(contest);
    }

    private void saveContest(Contest contest) {
        contestRepository.createContest(contest, new ContestRepository.ContestWriteCallback() {
            @Override
            public void onSuccess() {
                runOnUiThread(() -> {
                    showLoading(false);
                    Toast.makeText(CreateContestActivity.this,
                            "Contest created successfully!", Toast.LENGTH_LONG).show();
                    clearForm();
                    finish();
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    showLoading(false);
                    Toast.makeText(CreateContestActivity.this,
                            message != null ? message : "Failed to create contest",
                            Toast.LENGTH_SHORT).show();
                });
            }
        });
    }

    private void clearForm() {
        contestIdEditText.setText("");
        contestNameEditText.setText("");
        dateTimeEditText.setText("");
        durationEditText.setText("");
        maxParticipantsEditText.setText("1000");
        selectedDateTime = 0;
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        createButton.setEnabled(!show);
        clearButton.setEnabled(!show);
        contestIdEditText.setEnabled(!show);
        contestNameEditText.setEnabled(!show);
        dateTimeEditText.setEnabled(!show);
        durationEditText.setEnabled(!show);
        maxParticipantsEditText.setEnabled(!show);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
