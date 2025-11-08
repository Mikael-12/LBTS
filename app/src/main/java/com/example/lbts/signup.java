package com.example.lbts;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class signup extends AppCompatActivity {

    TextInputLayout studLayout;
    TextInputLayout emailLayout;
    TextInputLayout passLayout;
    TextInputLayout cpassLayout;

    TextInputEditText studInput;
    TextInputEditText emailInput;
    TextInputEditText passInput;
    TextInputEditText cpassInput;

    MaterialButton createBTN;
    TextView signinLink;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_account);

        initViews();
        setupListeners();
        setupBackPressedHandler();


    }

    private void initViews() {
        studLayout = findViewById(R.id.studentIdInputLayout);
        emailLayout = findViewById(R.id.emailInputLayout);
        passLayout = findViewById(R.id.passwordInputLayout);
        cpassLayout = findViewById(R.id.confirmPasswordInputLayout);

        studInput = findViewById(R.id.studentIdInput);
        emailInput = findViewById(R.id.emailInput);
        passInput = findViewById(R.id.passwordInput);
        cpassInput = findViewById(R.id.confirmPasswordInput);

        createBTN = findViewById(R.id.createAccountButton);
        signinLink = findViewById(R.id.signInLink);
    }

    private void setupListeners() {
        // Student ID validation
        studInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                validateStudentId();
            }
        });

        // Email validation
        emailInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                validateEmail();
            }
        });

        // Password validation
        passInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                validatePassword();
            }
        });

        // Confirm password validation
        cpassInput.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override
            public void afterTextChanged(Editable s) {
                validateConfirmPassword();
            }
        });

        // Create Account button click
        createBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSignUp();
            }
        });

        // Sign In link click
        signinLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Navigate back to Login
                Intent intent = new Intent(signup.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private boolean validateStudentId() {
        String studentId = studInput.getText().toString().trim();

        if (studentId.isEmpty()) {
            studLayout.setError("Student ID is required");
            return false;
        } else if (studentId.length() < 4) {
            studLayout.setError("Please enter a valid Student ID");
            return false;
        } else {
            studLayout.setError(null);
            return true;
        }
    }

    private boolean validateEmail() {
        String email = emailInput.getText().toString().trim();

        if (email.isEmpty()) {
            emailLayout.setError("Email is required");
            return false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            emailLayout.setError("Please enter a valid email");
            return false;
        } else {
            emailLayout.setError(null);
            return true;
        }
    }

    private boolean validatePassword() {
        String password = passInput.getText().toString();

        if (password.isEmpty()) {
            passLayout.setError("Password is required");
            return false;
        } else if (password.length() < 6) {
            passLayout.setError("Password must be at least 6 characters");
            return false;
        } else {
            passLayout.setError(null);
            return true;
        }
    }

    private boolean validateConfirmPassword() {
        String password = passInput.getText().toString();
        String confirmPassword = cpassInput.getText().toString();

        if (confirmPassword.isEmpty()) {
            cpassLayout.setError("Please confirm your password");
            return false;
        } else if (!confirmPassword.equals(password)) {
            cpassLayout.setError("Passwords do not match");
            return false;
        } else {
            cpassLayout.setError(null);
            return true;
        }
    }

    private void handleSignUp() {
        boolean isStudentIdValid = validateStudentId();
        boolean isEmailValid = validateEmail();
        boolean isPasswordValid = validatePassword();
        boolean isConfirmPasswordValid = validateConfirmPassword();

        if (isStudentIdValid && isEmailValid && isPasswordValid && isConfirmPasswordValid) {
            // Show loading state
            createBTN.setEnabled(false);
            createBTN.setText("Creating Account...");

            // Get form values
            final String studentId = studInput.getText().toString().trim();
            final String email = emailInput.getText().toString().trim();
            final String password = passInput.getText().toString();

            // Simulate API call with delay
            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    performSignUp(studentId, email, password);
                }
            }, 1500);
        }
    }

    private void performSignUp(String studentId, String email, String password) {
        // TODO: Implement actual sign up logic with API

        // For demo purposes
        Toast.makeText(this, "Account created successfully!", Toast.LENGTH_SHORT).show();

        // Navigate to Login screen
        Intent intent = new Intent(this, MainActivity.class);
        startActivity(intent);
        finish();

        // Reset button state (in case navigation fails)
        createBTN.setEnabled(true);
        createBTN.setText("Create Account");
    }

    private void setupBackPressedHandler() {
        // The new, recommended way to handle back presses
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Your custom logic here. For now, we just want the default behavior.

                // To perform the default action (finishing the activity),
                // we first disable this callback to prevent a loop, then call the dispatcher again.
                setEnabled(false);
                getOnBackPressedDispatcher().onBackPressed();
            }
        });
    }


}

