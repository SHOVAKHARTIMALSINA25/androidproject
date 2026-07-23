package com.example.hostelcare.util;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.hostelcare.model.User;

public class SessionManager {
    private static final String PREF_NAME = "HostelCarePrefs";
    private static final String KEY_TOKEN = "token";
    private static final String KEY_USER_ROLE = "user_role";
    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_USER_NAME = "user_name";
    private static final String KEY_USER_EMAIL = "user_email";
    private static final String KEY_HOSTEL_ID = "hostel_id";
    private static final String KEY_HOSTEL_NAME = "hostel_name";
    private static final String KEY_IS_LOGGED_IN = "isLoggedIn";

    private SharedPreferences sharedPreferences;
    private SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sharedPreferences.edit();
    }

    public void saveAuth(String token, User user) {
        editor.putString(KEY_TOKEN, token);
        editor.putString(KEY_USER_ROLE, user.getRole());
        editor.putInt(KEY_USER_ID, user.getId());
        editor.putString(KEY_USER_NAME, user.getName());
        editor.putString(KEY_USER_EMAIL, user.getEmail());
        
        if (user.getHostelId() != null) {
            editor.putInt(KEY_HOSTEL_ID, user.getHostelId());
        } else {
            editor.remove(KEY_HOSTEL_ID);
        }

        if (user.getHostelName() != null) {
            editor.putString(KEY_HOSTEL_NAME, user.getHostelName());
        } else {
            editor.remove(KEY_HOSTEL_NAME);
        }

        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.apply();
    }

    public void saveAuth(String token, String role, int userId, Integer hostelId) {
        editor.putString(KEY_TOKEN, token);
        editor.putString(KEY_USER_ROLE, role);
        editor.putInt(KEY_USER_ID, userId);
        if (hostelId != null) {
            editor.putInt(KEY_HOSTEL_ID, hostelId);
        } else {
            editor.remove(KEY_HOSTEL_ID);
        }
        editor.putBoolean(KEY_IS_LOGGED_IN, true);
        editor.apply();
    }

    public String getAuthToken() {
        return sharedPreferences.getString(KEY_TOKEN, null);
    }

    public String getUserRole() {
        return sharedPreferences.getString(KEY_USER_ROLE, null);
    }

    public int getUserId() {
        return sharedPreferences.getInt(KEY_USER_ID, -1);
    }

    public String getUserName() {
        return sharedPreferences.getString(KEY_USER_NAME, "");
    }

    public String getUserEmail() {
        return sharedPreferences.getString(KEY_USER_EMAIL, "");
    }

    public int getHostelId() {
        return sharedPreferences.getInt(KEY_HOSTEL_ID, -1);
    }

    public String getHostelName() {
        return sharedPreferences.getString(KEY_HOSTEL_NAME, "");
    }

    public boolean isLoggedIn() {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}
