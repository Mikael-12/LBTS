package com.example.lbts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ActivityLogActivity extends AppCompatActivity {

    RecyclerView activitiesRecyclerView;
    ActivityLogAdapter adapter;
    List<activitylog> activityLogs;

    // Bottom Navigation
    LinearLayout navLaptops;
    LinearLayout navRequest;
    LinearLayout navActivity;
    LinearLayout navLogout;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_log);

        initViews();
        setupRecyclerView();
        setupBottomNavigation();

    }

    private void initViews() {
        // RecyclerView
        activitiesRecyclerView = findViewById(R.id.activitiesRecyclerView);

        // Bottom Navigation
        navLaptops = findViewById(R.id.navLaptops);
        navRequest = findViewById(R.id.navRequest);
        navActivity = findViewById(R.id.navActivity);
        navLogout = findViewById(R.id.navLogout);
    }

    private void setupRecyclerView() {
        // Initialize empty list
        activityLogs = new ArrayList<>();

        // Create adapter
        adapter = new ActivityLogAdapter(this, activityLogs);

        // Set layout manager and adapter
        activitiesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        activitiesRecyclerView.setAdapter(adapter);
    }

    private void setupBottomNavigation() {
        // Navigate to Laptops (Admin Dashboard)
        navLaptops.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityLogActivity.this, admin.class);
                startActivity(intent);
                overridePendingTransition(0, 0);
                finish();
            }
        });

        // Navigate to Student Request
        navRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityLogActivity.this, request.class);
                startActivity(intent);
                overridePendingTransition(0, 0);
                finish();
            }
        });

        // Already on Activity Log
        navActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ActivityLogActivity.this,
                        "Already on Activity Log screen", Toast.LENGTH_SHORT).show();
            }
        });

        // Logout
        navLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showLogoutDialog();
            }
        });
    }

    private void loadActivityLogs() {
        // Clear existing logs
        activityLogs.clear();

        // TODO: Load from database
        // Example: activityLogs = DatabaseHelper.getAllActivityLogs();

        // Sample data for demonstration
        activityLogs.add(new activitylog(
                "10-23-2025 | 2:34 PM",
                "Dell Laptop (SN: 12X301) - reported damage - 12/2018 screen",
                "Damage Report"
        ));

        activityLogs.add(new activitylog(
                "10-23-2025 | 1:45 PM",
                "MSI Cyborg 2019A-425US - added to inventory",
                "Added Laptop"
        ));

        activityLogs.add(new activitylog(
                "10-23-2025 | 11:00AM",
                "Dell Laptop 407 (SN: 78223D4) - returned Laptop",
                "Laptop Return"
        ));

        activityLogs.add(new activitylog(
                "10-22-2025 | 3:15 PM",
                "Request approved for John Doe - HP EliteBook 840",
                "Request Approved"
        ));

        activityLogs.add(new activitylog(
                "10-22-2025 | 2:00 PM",
                "New request from Jane Smith for Lenovo ThinkPad X1",
                "New Request"
        ));

        activityLogs.add(new activitylog(
                "10-22-2025 | 10:30 AM",
                "Laptop maintenance completed - MSI Cyborg (SN: 425US)",
                "Maintenance"
        ));

        // Notify adapter that data has changed
        adapter.notifyDataSetChanged();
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
        Intent intent = new Intent(ActivityLogActivity.this, MainActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();

        Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh data when returning to this activity
        loadActivityLogs();
    }

    // Method to add new activity log (can be called from other activities)
    public static void addLog(String timeStamp, String description, String type) {
        // TODO: Save to database
        // DatabaseHelper.insertActivityLog(timeStamp, description, type);
    }
}
