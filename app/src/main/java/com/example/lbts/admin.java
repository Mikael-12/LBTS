package com.example.lbts;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

public class admin extends AppCompatActivity {
    TextView totalLaptopsText;
    TextView availableLaptopsText;
    TextView borrowedLaptopsText;

    TextView laptopBrandText;
    TextView laptopSerialText;
    TextView laptopModelText;
    TextView laptopStatusText;

    MaterialButton editButton;
    MaterialButton deleteButton;
    ImageView addLaptopButton;

    // Bottom Navigation
    LinearLayout navLaptops;
    LinearLayout navRequest;
    LinearLayout navActivity;
    LinearLayout navLogout;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_dashboard);

        initViews();
        setupListeners();
        setupOnBackPressed();
        loadData();

    }

    private void initViews() {
        // Statistics
        totalLaptopsText = findViewById(R.id.totalLaptopsText);
        availableLaptopsText = findViewById(R.id.availableLaptopsText);
        borrowedLaptopsText = findViewById(R.id.borrowedLaptopsText);

        // Laptop Details
        laptopBrandText = findViewById(R.id.laptopBrandText);
        laptopSerialText = findViewById(R.id.laptopSerialText);
        laptopModelText = findViewById(R.id.laptopModelText);
        laptopStatusText = findViewById(R.id.laptopStatusText);

        // Buttons
        editButton = findViewById(R.id.editButton);
        deleteButton = findViewById(R.id.deleteButton);
        addLaptopButton = findViewById(R.id.addLaptopButton);

        // Bottom Navigation
        navLaptops = findViewById(R.id.navLaptops);
        navRequest = findViewById(R.id.navRequest);
        navActivity = findViewById(R.id.navActivity);
        navLogout = findViewById(R.id.navLogout);
    }

    private void loadData() {
        // TODO: Load from database
        //can continue with the database
        // Sample data
        totalLaptopsText.setText("1");
        availableLaptopsText.setText("1");
        borrowedLaptopsText.setText("1");

        laptopBrandText.setText("MSI");
        laptopSerialText.setText("453-NC21");
        laptopModelText.setText("CYBORG 15 UCX12");
        laptopStatusText.setText("Available");
    }

    private void setupListeners() {
        // Add Laptop
        addLaptopButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(admin.this,
                        "Navigate to Add Laptop", Toast.LENGTH_SHORT).show();
                // TODO: Navigate to AddLaptopActivity
                // Intent intent = new Intent(AdminManageLaptopsActivity.this, AddLaptopActivity.class);
                // startActivity(intent);
            }
        });

        // Edit Button
        editButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(admin.this,
                        "Edit Laptop", Toast.LENGTH_SHORT).show();
                // TODO: Navigate to EditLaptopActivity
                // Intent intent = new Intent(AdminManageLaptopsActivity.this, EditLaptopActivity.class);
                // intent.putExtra("laptop_id", laptopId);
                // startActivity(intent);
            }
        });

        // Delete Button
        deleteButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Show confirmation dialog before deleting
                Toast.makeText(admin.this,
                        "Delete Laptop (show confirmation dialog)", Toast.LENGTH_SHORT).show();
            }
        });


        // Bottom Navigation
        navLaptops.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Already on this screen
                Toast.makeText(admin.this,
                        "Already on Laptops screen", Toast.LENGTH_SHORT).show();
            }
        });

        navRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(admin.this,
                        request.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
            }
        });

        navActivity.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(admin.this,
                        ActivityLogActivity.class);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                finish();
            }
        });

        navLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Instead of logging out directly, show the confirmation dialog
                showLogoutConfirmationDialog();
            }
        });

    }


    private void showLogoutConfirmationDialog() {
        new AlertDialog.Builder(admin.this)
                .setTitle("Confirm Logout")
                .setMessage("Are you sure you want to log out?")
                .setPositiveButton("Logout", (dialog, which) -> {
                    // This is the actual logout logic
                    clearCredentials();
                    Intent intent = new Intent(admin.this, MainActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton("Cancel", (dialog, which) -> {
                    dialog.dismiss();
                })
                .show();
    }

    private void setupOnBackPressed() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Simply call the new dialog method
                showLogoutConfirmationDialog();

                overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
            }
        });
    }

    private void clearCredentials() {
        android.content.SharedPreferences sharedPreferences = getSharedPreferences("LBTS_PREFS", MODE_PRIVATE);
        android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.remove("saved_student_id");
        editor.remove("remember_me");
        editor.apply();
    }


}
