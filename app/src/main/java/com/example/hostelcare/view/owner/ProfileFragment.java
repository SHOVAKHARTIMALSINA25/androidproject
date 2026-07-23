package com.example.hostelcare.view.owner;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageView;
import android.widget.EditText;
import android.widget.ProgressBar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.example.hostelcare.R;
import com.example.hostelcare.model.User;
import com.example.hostelcare.model.PasswordRequest;
import com.example.hostelcare.util.SessionManager;
import com.example.hostelcare.view.LoginActivity;
import com.example.hostelcare.viewmodel.OwnerViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class ProfileFragment extends Fragment {

    private TextView tvHostelName, tvOwnerName, tvAddress, tvPhone, tvEmail;
    private ImageView ivProfileLogo;
    private TextInputEditText etCurrentPassword, etNewPassword, etConfirmPassword;
    private MaterialButton btnUpdatePassword, btnLogout;
    private ImageView btnEditPhone;
    
    private OwnerViewModel viewModel;
    private SessionManager sessionManager;
    private User currentUser;
    private ProgressBar progressBar;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        sessionManager = new SessionManager(requireContext());
        viewModel = new ViewModelProvider(this).get(OwnerViewModel.class);

        initViews(view);
        setupClickListeners();
        loadProfile();

        return view;
    }

    private void initViews(View view) {
        ivProfileLogo = view.findViewById(R.id.iv_profile_logo);
        tvHostelName = view.findViewById(R.id.tv_profile_hostel_name);
        tvOwnerName = view.findViewById(R.id.tv_profile_owner_name);
        tvAddress = view.findViewById(R.id.tv_profile_address);
        tvPhone = view.findViewById(R.id.tv_profile_phone);
        tvEmail = view.findViewById(R.id.tv_profile_email);
        
        btnEditPhone = view.findViewById(R.id.btn_edit_phone);
        
        etCurrentPassword = view.findViewById(R.id.et_current_password);
        etNewPassword = view.findViewById(R.id.et_new_password);
        etConfirmPassword = view.findViewById(R.id.et_confirm_password);
        btnUpdatePassword = view.findViewById(R.id.btn_update_password);
        btnLogout = view.findViewById(R.id.btn_logout);
        
        progressBar = view.findViewById(R.id.pb_profile);
    }

    private void setupClickListeners() {
        btnEditPhone.setOnClickListener(v -> {
            if (currentUser != null) {
                showEditPhoneDialog();
            }
        });

        btnUpdatePassword.setOnClickListener(v -> handlePasswordUpdate());

        btnLogout.setOnClickListener(v -> handleLogout());
    }

    private void loadProfile() {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);

        viewModel.getProfile(token).observe(getViewLifecycleOwner(), user -> {
            if (progressBar != null) progressBar.setVisibility(View.GONE);
            if (user != null) {
                currentUser = user;
                updateUI(user);
                sessionManager.saveAuth(sessionManager.getAuthToken(), user);
            }
        });
    }

    private void updateUI(User user) {
        tvHostelName.setText(user.getHostelName());
        tvOwnerName.setText(user.getName());
        tvAddress.setText(user.getAddress());
        tvPhone.setText(user.getPhone());
        tvEmail.setText(user.getEmail());
        
        // Load image if available (Glide can be added later)
        /*
        if (user.getHostelLogo() != null && !user.getHostelLogo().isEmpty()) {
            Glide.with(this).load(user.getHostelLogo()).into(ivProfileLogo);
        }
        */
    }

    private void showEditPhoneDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Edit Phone Number");

        final EditText input = new EditText(requireContext());
        input.setText(currentUser.getPhone());
        input.setPadding(40, 40, 40, 40);
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            String newValue = input.getText().toString().trim();
            if (!newValue.isEmpty()) {
                updatePhone(newValue);
            }
        });
        builder.setNegativeButton("Cancel", (dialog, which) -> dialog.cancel());

        builder.show();
    }

    private void updatePhone(String newPhone) {
        String token = sessionManager.getAuthToken();
        if (token == null) return;

        currentUser.setPhone(newPhone);
        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);
        
        viewModel.updateProfile(token, currentUser).observe(getViewLifecycleOwner(), user -> {
            if (progressBar != null) progressBar.setVisibility(View.GONE);
            if (user != null) {
                currentUser = user;
                tvPhone.setText(newPhone);
                Toast.makeText(getActivity(), "Phone updated successfully", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getActivity(), "Update failed", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void handlePasswordUpdate() {
        String currentPass = etCurrentPassword.getText().toString();
        String newPass = etNewPassword.getText().toString();
        String confirmPass = etConfirmPassword.getText().toString();

        if (currentPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
            Toast.makeText(getContext(), "All fields are required", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!newPass.equals(confirmPass)) {
            Toast.makeText(getContext(), "New passwords do not match", Toast.LENGTH_SHORT).show();
            return;
        }

        String token = sessionManager.getAuthToken();
        if (token == null) return;

        PasswordRequest request = new PasswordRequest(currentPass, newPass, confirmPass);
        
        if (progressBar != null) progressBar.setVisibility(View.VISIBLE);
        
        viewModel.changePassword(token, request).observe(getViewLifecycleOwner(), success -> {
            if (progressBar != null) progressBar.setVisibility(View.GONE);
            if (success != null && success) {
                Toast.makeText(getContext(), "Password changed successfully. Please login again.", Toast.LENGTH_LONG).show();
                handleLogout();
            } else {
                Toast.makeText(getContext(), "Failed to change password. Check current password.", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void handleLogout() {
        sessionManager.logout();
        Intent intent = new Intent(getActivity(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        if (getActivity() != null) getActivity().finish();
    }
}
