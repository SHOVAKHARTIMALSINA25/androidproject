package com.example.hostelcare.view.owner;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelcare.R;
import com.example.hostelcare.model.Hostel;
import com.example.hostelcare.view.adapter.HostelAdapter;
import com.example.hostelcare.view.guest.HostelDetailActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class OwnerHomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_owner_home);

        setupClickListeners();
        setupBottomNav();
        setupOwnerHostels();
    }

    private void setupClickListeners() {
        findViewById(R.id.btnOwnerProfile).setOnClickListener(v -> 
            startActivity(new Intent(this, com.example.hostelcare.view.guest.GuestHomeActivity.class)));

        findViewById(R.id.btnAddHostel).setOnClickListener(v -> 
            Toast.makeText(this, "Add Hostel Feature Coming Soon", Toast.LENGTH_SHORT).show());
        
        findViewById(R.id.btnManageRooms).setOnClickListener(v -> 
            Toast.makeText(this, "Room Management Coming Soon", Toast.LENGTH_SHORT).show());
            
        findViewById(R.id.btnOwnerChat).setOnClickListener(v -> 
            startActivity(new Intent(this, com.example.hostelcare.view.chat.ChatActivity.class)));
            
        findViewById(R.id.btnRevenue).setOnClickListener(v -> 
            Toast.makeText(this, "Revenue Analytics Coming Soon", Toast.LENGTH_SHORT).show());
    }

    private void setupBottomNav() {
        BottomNavigationView bottomNav = findViewById(R.id.ownerBottomNav);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_chat) {
                startActivity(new Intent(this, com.example.hostelcare.view.chat.ChatActivity.class));
                return true;
            }
            return true;
        });
        
        // Prevent re-selection scroll behavior
        bottomNav.setOnItemReselectedListener(item -> {});
    }

    private void setupOwnerHostels() {
        RecyclerView rv = findViewById(R.id.rvOwnerHostels);
        List<Hostel> hostels = new ArrayList<>();
        hostels.add(new Hostel("New Shantikunja", "Pokhara", 4.8, 652, 14000, 3, "Top Rated", 
                "Mixed", true, "24/7 Backup", "Tanker Backup", "100 Mbps", "Luxurious hostel in Pokhara."));

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new HostelAdapter(hostels, hostel -> {
            Intent intent = new Intent(this, HostelDetailActivity.class);
            intent.putExtra("hostel", hostel);
            startActivity(intent);
        }));
    }
}