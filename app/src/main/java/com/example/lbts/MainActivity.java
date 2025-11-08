package com.example.lbts;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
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
        //studentid validation
        StudNoInput.addTextChangedListener(new TextWatcher() {

            @Override
            public void afterTextChanged(Editable s) {
                validateStudNo();
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });

        //password validation textchange
        passwordInput.addTextChangedListener(new TextWatcher() {


            @Override
            public void afterTextChanged(Editable s) {
                validatePassword();
            }

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }
        });

        //Sign in button
        signInBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleSignin();
            }
        });

        //Create an account
        createAccountBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "Navigate to Sign up", Toast.LENGTH_SHORT).show();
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

    private boolean validateStudNo() {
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
    }

    private boolean handleSignin() {
        boolean isStudNoValid = validateStudNo();
        boolean isPasswordValid = validatePassword();

        if (isStudNoValid && isPasswordValid) {

            //show loading state
            signInBtn.setEnabled(true);
            signInBtn.setText("Signing In....");

            final String StudNo = StudNoInput.getText().toString().trim();
            final String password = passwordInput.getText().toString().trim();
            final boolean remember = rememberMe.isChecked();


            new Handler().postDelayed(new Runnable() {
                @Override
                public void run() {
                    //hide loading state
                    performLogin(StudNo, password, remember);
                }
            }, 2000);
            return true;
        }
        return false;
    }

    private void performLogin(String StudNo, String password, boolean remember) {
        //SAMPLE DATA
        if (StudNo.equals("2023400329") && password.equals("pogi1234")) {
            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();

            if (remember) {
                saveCredentials(StudNo);
            }
        } else {
            Toast.makeText(this, "Invalid Student ID or Password", Toast.LENGTH_SHORT).show();
        }

        signInBtn.setEnabled(true);
        signInBtn.setText("Sign In");
    }

    //store the credentials
    private void saveCredentials(String StudID) {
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