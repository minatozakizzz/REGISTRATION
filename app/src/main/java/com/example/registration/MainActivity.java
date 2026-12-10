package com.example.registration;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    static final String EXTRA_NAME = "com.example.registration.NAME";
    static final String EXTRA_ADDRESS = "com.example.registration.ADDRESS";
    static final String EXTRA_EMAIL = "com.example.registration.EMAIL";
    static final String EXTRA_CONTACT = "com.example.registration.CONTACT";

    private EditText fullName;
    private EditText address;
    private EditText email;
    private EditText contact;
    private EditText password;
    private EditText confirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fullName = findViewById(R.id.etFullName);
        address = findViewById(R.id.etAddress);
        email = findViewById(R.id.etEmail);
        contact = findViewById(R.id.etContactNo);
        password = findViewById(R.id.etPassword);
        confirmPassword = findViewById(R.id.etConfirmPassword);

        Button register = findViewById(R.id.btnRegister);
        register.setOnClickListener(view -> submitRegistration());
    }

    private void submitRegistration() {
        String nameValue = fullName.getText().toString().trim();
        String addressValue = address.getText().toString().trim();
        String emailValue = email.getText().toString().trim();
        String contactValue = contact.getText().toString().trim();
        String passwordValue = password.getText().toString();
        String confirmPasswordValue = confirmPassword.getText().toString();

        if (nameValue.isEmpty()) {
            fullName.setError("Enter your full name");
            fullName.requestFocus();
            return;
        }
        if (addressValue.isEmpty()) {
            address.setError("Enter your address");
            address.requestFocus();
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(emailValue).matches()) {
            email.setError("Enter a valid email address");
            email.requestFocus();
            return;
        }
        if (contactValue.isEmpty()) {
            contact.setError("Enter your contact number");
            contact.requestFocus();
            return;
        }
        if (passwordValue.isEmpty()) {
            password.setError("Enter a password");
            password.requestFocus();
            return;
        }
        if (!passwordValue.equals(confirmPasswordValue)) {
            confirmPassword.setError("Passwords do not match");
            confirmPassword.requestFocus();
            return;
        }

        Intent intent = new Intent(this, profile.class);
        intent.putExtra(EXTRA_NAME, nameValue);
        intent.putExtra(EXTRA_ADDRESS, addressValue);
        intent.putExtra(EXTRA_EMAIL, emailValue);
        intent.putExtra(EXTRA_CONTACT, contactValue);
        startActivity(intent);
    }
}
