package com.example.qxngrocery;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Map;

public class SignUpActivity extends AppCompatActivity {

    private EditText firstNameInput, lastNameInput, usernameInput, emailInput, phoneInput, passwordInput, confirmPasswordInput;
    private ImageView togglePasswordVisibility, toggleConfirmPasswordVisibility;
    private Button signUpButton;
    private TextView txtLoginLink;

    private boolean isPasswordVisible = false;
    private boolean isConfirmPasswordVisible = false;

    private static final String REGISTER_URL = "https://qxngrocery.swuitapp.com/signup.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Initialize views
        firstNameInput = findViewById(R.id.first_name_input);
        lastNameInput = findViewById(R.id.last_name_input);
        usernameInput = findViewById(R.id.username_input);
        emailInput = findViewById(R.id.email_input);
        phoneInput = findViewById(R.id.phone_input);
        passwordInput = findViewById(R.id.password_input);
        confirmPasswordInput = findViewById(R.id.confirm_password_input);

        togglePasswordVisibility = findViewById(R.id.togglePasswordVisibility);
        toggleConfirmPasswordVisibility = findViewById(R.id.toggleConfirmPasswordVisibility);
        signUpButton = findViewById(R.id.sign_up_button);
        txtLoginLink = findViewById(R.id.txtLoginLink);

        // Password visibility toggle
        togglePasswordVisibility.setOnClickListener(v -> {
            if (isPasswordVisible) {
                passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                togglePasswordVisibility.setImageResource(R.drawable.visible); // Assuming visible is the 'eye-closed' icon
            } else {
                passwordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                togglePasswordVisibility.setImageResource(R.drawable.visibleon); // Assuming visibleon is the 'eye-open' icon
            }
            passwordInput.setSelection(passwordInput.length());
            isPasswordVisible = !isPasswordVisible;
        });

        // Confirm password visibility toggle
        toggleConfirmPasswordVisibility.setOnClickListener(v -> {
            if (isConfirmPasswordVisible) {
                confirmPasswordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
                toggleConfirmPasswordVisibility.setImageResource(R.drawable.visible); // Assuming visible is the 'eye-closed' icon
            } else {
                confirmPasswordInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
                toggleConfirmPasswordVisibility.setImageResource(R.drawable.visibleon); // Assuming visibleon is the 'eye-open' icon
            }
            confirmPasswordInput.setSelection(confirmPasswordInput.length());
            isConfirmPasswordVisible = !isConfirmPasswordVisible;
        });

        // Sign Up button click
        signUpButton.setOnClickListener(v -> {
            String firstName = firstNameInput.getText().toString().trim();
            String lastName = lastNameInput.getText().toString().trim();
            String username = usernameInput.getText().toString().trim();
            String email = emailInput.getText().toString().trim();
            String phone = phoneInput.getText().toString().trim();
            String password = passwordInput.getText().toString().trim();
            String confirmPassword = confirmPasswordInput.getText().toString().trim();

            if (firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() ||
                    email.isEmpty() || phone.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else if (!password.equals(confirmPassword)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
            } else {
                registerUser(firstName, lastName, username, email, phone, password, confirmPassword);
            }
        });

        // Go to Login screen
        txtLoginLink.setOnClickListener(v -> {
            startActivity(new Intent(SignUpActivity.this, LoginActivity.class));
            finish();
        });
    }

    // Function to register user via PHP backend
    private void registerUser(String firstName, String lastName, String username, String email, String phone, String password, String confirmPassword) {
        StringRequest request = new StringRequest(Request.Method.POST, REGISTER_URL,
                response -> {
                    Log.d("VOLLEY_RESPONSE", response);
                    try {
                        JSONObject json = new JSONObject(response);
                        boolean success = json.getBoolean("success");
                        String message = json.getString("message");

                        Toast.makeText(SignUpActivity.this, message, Toast.LENGTH_SHORT).show();
                        if (success) {
                            startActivity(new Intent(SignUpActivity.this, LoginActivity.class));
                            finish();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(SignUpActivity.this, "Response parsing error", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    String msg;
                    if (error.networkResponse != null) {
                        int statusCode = error.networkResponse.statusCode;
                        msg = "Server Error: " + statusCode;

                        // 🌟 ENHANCED ERROR LOGGING (Crucial for debugging 500 errors)
                        if (error.networkResponse.data != null) {
                            try {
                                // Attempt to read the error body, which contains PHP fatal errors
                                String errorBody = new String(error.networkResponse.data, "UTF-8");
                                Log.e("VOLLEY_ERROR_BODY", "Status " + statusCode + " Body: " + errorBody);
                                msg += " (Check Logcat for details)";
                            } catch (UnsupportedEncodingException e) {
                                Log.e("VOLLEY_ERROR_BODY", "Failed to parse error body.", e);
                            }
                        }
                    } else {
                        msg = "Network Error: " + error.toString();
                    }
                    Log.e("VOLLEY_ERROR", msg);
                    Toast.makeText(SignUpActivity.this, msg, Toast.LENGTH_LONG).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("first_name", firstName);
                params.put("last_name", lastName);
                params.put("username", username);
                params.put("email", email);
                params.put("phone_number", phone);
                params.put("password", password);
                params.put("confirm_password", confirmPassword);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}