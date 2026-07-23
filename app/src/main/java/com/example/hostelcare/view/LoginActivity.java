package com.example.hostelcare.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.example.hostelcare.R;
import com.example.hostelcare.model.User;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.view.guest.GuestHomeActivity;
import com.example.hostelcare.viewmodel.LoginViewModel;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {
    private LoginViewModel loginViewModel;
    private SessionManager sessionManager;
    private TextInputEditText etEmail, etPassword;
    private View progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        sessionManager = new SessionManager(this);
        
        /* 
        // Check if already logged in
        if (sessionManager.isLoggedIn()) {
            navigateToHome(sessionManager.getUserRole());
            return;
        }
        */

        loginViewModel = new ViewModelProvider(this).get(LoginViewModel.class);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        progressBar = findViewById(R.id.progressBar);

        findViewById(R.id.btnLogin).setOnClickListener(v -> handleLogin());
    }

    private void handleLogin() {
        if (etEmail.getText() == null || etPassword.getText() == null) return;

        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        progressBar.setVisibility(View.VISIBLE);
        loginViewModel.login(email, password).observe(this, response -> {
            progressBar.setVisibility(View.GONE);
            if (response != null && response.getUser() != null) {
                User user = response.getUser();
                sessionManager.saveAuth(response.getToken(), user);
                Toast.makeText(this,"Login Successful",Toast.LENGTH_SHORT).show();
                navigateToHome(user.getRole());
            } else {
                Toast.makeText(this,"Login Failed",Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void navigateToHome(String role) {
        Intent intent;
        if ("owner".equalsIgnoreCase(role)) {
            intent = new Intent(this, com.example.hostelcare.view.owner.MainActivity.class);
        } else {
            intent = new Intent(this, GuestHomeActivity.class);
        }
        startActivity(intent);
        finish();
    }
}