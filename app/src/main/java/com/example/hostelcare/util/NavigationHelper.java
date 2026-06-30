package com.example.hostelcare.util;

import android.app.Activity;
import android.content.Intent;
import com.example.hostelcare.R;
import com.example.hostelcare.view.guest.ComplaintsActivity;
import com.example.hostelcare.view.guest.GuestHomeActivity;
import com.example.hostelcare.view.guest.HostelListActivity;
import com.example.hostelcare.view.guest.ProfileActivity;
import com.example.hostelcare.view.chat.ChatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class NavigationHelper {

    public static void setupBottomNav(Activity activity, int selectedItemId) {
        BottomNavigationView bottomNav = activity.findViewById(R.id.bottomNav);
        if (bottomNav == null) return;

        bottomNav.setSelectedItemId(selectedItemId);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == selectedItemId) return true;

            Intent intent = null;
            if (itemId == R.id.nav_home) {
                intent = new Intent(activity, GuestHomeActivity.class);
            } else if (itemId == R.id.nav_search) {
                intent = new Intent(activity, HostelListActivity.class);
            } else if (itemId == R.id.nav_complaints) {
                intent = new Intent(activity, ComplaintsActivity.class);
            } else if (itemId == R.id.nav_chat) {
                intent = new Intent(activity, ChatActivity.class);
            } else if (itemId == R.id.nav_profile) {
                intent = new Intent(activity, ProfileActivity.class);
            }

            if (intent != null) {
                intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                activity.startActivity(intent);
                activity.overridePendingTransition(0, 0);
                return true;
            }
            return false;
        });
    }
}