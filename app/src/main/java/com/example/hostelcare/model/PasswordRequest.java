package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;

public class PasswordRequest {
    @SerializedName("current_password")
    private String currentPassword;
    
    @SerializedName("new_password")
    private String newPassword;
    
    @SerializedName("new_password_confirmation")
    private String newPasswordConfirmation;

    public PasswordRequest(String currentPassword, String newPassword, String newPasswordConfirmation) {
        this.currentPassword = currentPassword;
        this.newPassword = newPassword;
        this.newPasswordConfirmation = newPasswordConfirmation;
    }
}
