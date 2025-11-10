package com.example.lbts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class request extends AppCompatActivity {
    // Statistics TextViews
    TextView pendingRequestText;
    TextView approvedText;
    TextView rejectedText;

    // Request Details TextViews
    TextView studentNameText;
    TextView studentIdText;
    TextView laptopRequestText;
    TextView requestStatusText;
    TextView durationText;

    // Action Buttons
    MaterialButton approveButton;
    MaterialButton rejectButton;

    // Bottom Navigation
    LinearLayout navLaptops;
    LinearLayout navRequest;
    LinearLayout navActivity;
    LinearLayout navLogout;

    // Sample data counters
    int pendingCount = 1;
    int approvedCount = 1;
    int rejectedCount = 1;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.request);

        initializeViews();
        loadStatistics();
        loadRequestDetails();
        setupActionButtons();
        setupBottomNavigation();
    }

    private void initializeViews() {
        // Statistics
        pendingRequestText = findViewById(R.id.pendingRequestText);
        approvedText = findViewById(R.id.approvedText);
        rejectedText = findViewById(R.id.rejectedText);

        // Request Details
        studentNameText = findViewById(R.id.studentNameText);
        studentIdText = findViewById(R.id.studentIdText);
        laptopRequestText = findViewById(R.id.laptopRequestText);
        requestStatusText = findViewById(R.id.requestStatusText);
        durationText = findViewById(R.id.durationText);

        // Action Buttons
        approveButton = findViewById(R.id.approveButton);
        rejectButton = findViewById(R.id.rejectButton);

        // Bottom Navigation
        navLaptops = findViewById(R.id.navLaptops);
        navRequest = findViewById(R.id.navRequest);
        navActivity = findViewById(R.id.navActivity);
        navLogout = findViewById(R.id.navLogout);
    }

    private void loadStatistics() {
        // TODO: Load from database
        pendingRequestText.setText(String.valueOf(pendingCount));
        approvedText.setText(String.valueOf(approvedCount));
        rejectedText.setText(String.valueOf(rejectedCount));
    }

    private void loadRequestDetails() {
        // TODO: Load from database
        // Sample data is already set in XML
        studentNameText.setText("Michael Tan");
        studentIdText.setText("2023b-04403");
        laptopRequestText.setText("CYBORG 15 UCX12");
        requestStatusText.setText("Pending");
        durationText.setText("Oct 28, 2025 - 1:00AM to 3:00PM");
    }

    private void setupActionButtons() {
        approveButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleApprove();
            }
        });

        rejectButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleReject();
            }
        });
    }

    private void handleApprove() {
        new AlertDialog.Builder(this)
                .setTitle("Approve Request")
                .setMessage("Are you sure you want to approve this request?")
                .setPositiveButton("Approve", (dialog, which) -> {
                    // Update request status to approved
                    requestStatusText.setText("Approved");
                    requestStatusText.setBackgroundResource(R.drawable.avail);

                    // Update statistics
                    pendingCount--;
                    approvedCount++;
                    loadStatistics();

                    // Disable buttons after action
                    approveButton.setEnabled(false);
                    rejectButton.setEnabled(false);

                    Toast.makeText(this, "Request Approved Successfully", Toast.LENGTH_SHORT).show();

                    // TODO: Update database
                    // DatabaseHelper.updateRequestStatus(requestId, "approved");
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void handleReject() {
        new AlertDialog.Builder(this)
                .setTitle("Reject Request")
                .setMessage("Are you sure you want to reject this request?")
                .setPositiveButton("Reject", (dialog, which) -> {
                    // Update request status to rejected
                    requestStatusText.setText("Rejected");
                    requestStatusText.setBackgroundResource(R.color.rejected);

                    // Update statistics
                    pendingCount--;
                    rejectedCount++;
                    loadStatistics();

                    // Disable buttons after action
                    approveButton.setEnabled(false);
                    rejectButton.setEnabled(false);

                    Toast.makeText(this, "Request Rejected", Toast.LENGTH_SHORT).show();

                    // TODO: Update database
                    // DatabaseHelper.updateRequestStatus(requestId, "rejected");
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void setupBottomNavigation() {
        navLaptops.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Admin Dashboard (Laptops)
                Intent intent = new Intent(request.this, admin.class);
                startActivity(intent);
                overridePendingTransition(0, 0);
                finish();
            }
        });

        navRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Already on Request page
                Toast.makeText(request.this,
                        "Already on Request screen", Toast.LENGTH_SHORT).show();
            }
        });

        navActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate to Activity Log
                Intent intent = new Intent(request.this, ActivityLogActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_right);
                finish();
            }
        });

        navLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLogoutDialog();
            }
        });
    }

    private void showLogoutDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Yes", (dialog, which) -> {
                    logout();
                })
                .setNegativeButton("No", null)
                .show();
    }

    private void logout() {
        // Clear saved credentials
        getSharedPreferences("LBTS_PREFS", MODE_PRIVATE)
                .edit()
                .clear()
                .apply();

        // Navigate to Login
        Intent intent = new Intent(request.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();

        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh data when returning to this activity
        loadStatistics();
        loadRequestDetails();
    }
}

