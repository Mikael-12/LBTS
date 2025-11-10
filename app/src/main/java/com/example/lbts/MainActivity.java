package com.example.lbts;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class MainActivity extends AppCompatActivity {

    TextInputLayout StudNoInputLayout;
    TextInputLayout passwordInputLayout;
    TextInputEditText StudNoInput;
    TextInputEditText passwordInput;
    CheckBox rememberMe;

    MaterialButton signInBtn;
    MaterialButton createAccountBtn;

    TextView forgotPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        initViews();

        setupListeners();
    }

    private void initViews() {
        StudNoInputLayout = findViewById(R.id.StudNoInputLayout);
        passwordInputLayout = findViewById(R.id.passwordInputLayout);
        StudNoInput = findViewById(R.id.StudnoInput);
        passwordInput = findViewById(R.id.passwordInput);
        rememberMe = findViewById(R.id.rememberMe);
        signInBtn = findViewById(R.id.signInButton);
        createAccountBtn = findViewById(R.id.createAccountButton);
        forgotPassword = findViewById(R.id.forgotPassword);
    }

    private void setupListeners() {
        //Sign in button
        signInBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSignin();
            }
        });

        //Create an account
        //wala pa redirection
        //wala pa intent
        createAccountBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, signup.class);
                startActivity(intent);
            }
        });

        //Forgot password
        forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Navigate to Forgot password", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /*private boolean validateStudNo() {
        String StudNo = StudNoInput.getText().toString().trim();

        if (StudNo.isEmpty()) {
            StudNoInputLayout.setError("Student ID is required");
            return false;
        } else if (StudNo.length() > 5) {
            StudNoInputLayout.setError("Please enter a alid Student ID");
            return false;
        } else
            StudNoInputLayout.setError(null);
        return true;
    }

    private boolean validatePassword() {
        String password = passwordInput.getText().toString().trim();
        if (password.isEmpty()) {
            passwordInputLayout.setError("Password is required");
            return false;
        } else if (password.length() < 6) {
            passwordInputLayout.setError("Password must be at least 6 characters");
            return false;
        } else
            passwordInputLayout.setError(null);
        return true;
    }*/ //other version of validation
    private boolean validateInputs() {
        String StudNo = StudNoInput.getText().toString().trim();
        String password = passwordInput.getText().toString().trim();
        boolean isValid = true;

        // Check if Student ID is empty
        if (StudNo.isEmpty()) {
            StudNoInputLayout.setError("Student ID is required");
            isValid = false;
        } else {
            StudNoInputLayout.setError(null);
        }

        // Check if Password is empty
        if (password.isEmpty()) {
            passwordInputLayout.setError("Password is required");
            isValid = false;
        } else {
            passwordInputLayout.setError(null);
        }

        return isValid;
    }

    private void handleSignin() {
        if (!validateInputs()) {
            return; // Stop if validation fails
        }
        signInBtn.setEnabled(false);
        signInBtn.setText("Signing In...");

        final String StudNo = StudNoInput.getText().toString().trim();
        final String password = passwordInput.getText().toString().trim();
        final boolean remember = rememberMe.isChecked();

        // Simulate API call with delay

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                performLogin(StudNo, password, remember);
            }
        }, 1500);
    }

    private void performLogin(String StudNo, String password, boolean remember) {
        // SAMPLE ACCOUNTS FOR DIFFERENT ROLES
        String role = "";
        boolean loginSuccess = false;

        // ADMIN ACCOUNT
        if (StudNo.equals("123456798") && password.equals("admin123")) {
            role = "admin";
            loginSuccess = true;
        }
        // STAFF ACCOUNT
        else if (StudNo.equals("001122334455") && password.equals("staff123")) {
            role = "staff";
            loginSuccess = true;
        }
        // STUDENT ACCOUNT
        else if (StudNo.equals("2023400329") && password.equals("pogi1234")) {
            role = "student";
            loginSuccess = true;
        }
        if (loginSuccess) {
            Toast.makeText(this, "Login Successful! Welcome " + role.toUpperCase(), Toast.LENGTH_SHORT).show();

            // Save credentials if remember me is checked
            if (remember) {
                saveCredentials(StudNo, role);
            }
            Intent intent;
            //wala pa direction nang intent
            //gagawa palang nang intent
            switch (role) {
                case "admin":
                    intent = new Intent(MainActivity.this, admin.class);
                    break;
                case "staff":
                    intent = new Intent(MainActivity.this, staff.class);
                    break;
                case "student":
                    intent = new Intent(MainActivity.this, student.class);
                    break;
                default:
                    intent = new Intent(MainActivity.this, student.class);
                    break;
            }

            intent.putExtra("user_id", StudNo);
            intent.putExtra("role", role);
            startActivity(intent);
            finish(); // Close login activity

        } else {
            Toast.makeText(this, "Invalid ID or Password", Toast.LENGTH_SHORT).show();

            // Reset button state
            signInBtn.setEnabled(true);
            signInBtn.setText("Sign In");
        }
    }


    //store the credentials
    private void saveCredentials(String StudID, String role) {
        SharedPreferences sharedPreferences = getSharedPreferences("LBTS_PREFS", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("saved_student_id", StudID);
        editor.putBoolean("remember_me", true);
        editor.apply();
    }

    private void loadCredentials() {
        SharedPreferences sharedPreferences = getSharedPreferences("LBTS_PREFS", MODE_PRIVATE);
        boolean rememberchecked = sharedPreferences.getBoolean("remember_me", false);

        if (rememberchecked) {
            String savedStudID = sharedPreferences.getString("saved_student_ID", "");
            StudNoInput.setText(savedStudID);
            rememberMe.setChecked(true);
        }

    }


    @Override
    protected void onResume() {
        super.onResume();
        // Load saved credentials if remember me was checked
        loadCredentials();
    }

}