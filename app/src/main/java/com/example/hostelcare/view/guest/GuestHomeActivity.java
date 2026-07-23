package com.example.hostelcare.view.guest;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelcare.R;
import com.example.hostelcare.model.City;
import com.example.hostelcare.model.Hostel;
import com.example.hostelcare.util.NavigationHelper;
import com.example.hostelcare.view.adapter.BookingAdapter;
import com.example.hostelcare.view.adapter.CityAdapter;
import com.example.hostelcare.view.adapter.HostelAdapter;
import com.google.android.material.snackbar.Snackbar;
import com.example.hostelcare.util.SessionManager;
import androidx.lifecycle.ViewModelProvider;
import com.example.hostelcare.viewmodel.GuestViewModel;
import java.util.ArrayList;
import java.util.List;

public class GuestHomeActivity extends AppCompatActivity {

    private GuestViewModel guestViewModel;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        sessionManager = new SessionManager(this);
        if (!sessionManager.isLoggedIn() || !"guest".equalsIgnoreCase(sessionManager.getUserRole())) {
            Intent intent = new Intent(this, com.example.hostelcare.view.LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return;
        }

        setContentView(R.layout.activity_guest_home);

        guestViewModel = new ViewModelProvider(this).get(GuestViewModel.class);

        setupClickListeners();
        setupBottomNav();
        setupTopHostels();
        setupCities();
        setupBookings();
    }

    private void setupClickListeners() {
        findViewById(R.id.btnFindHostel).setOnClickListener(v -> {
            startActivity(new Intent(this, HostelListActivity.class));
        });

        findViewById(R.id.btnMyBookings).setOnClickListener(v -> {
            // Smooth scroll to bookings section
            androidx.core.widget.NestedScrollView scrollView = findViewById(R.id.nestedScrollView);
            View targetView = findViewById(R.id.rvBookings);
            scrollView.smoothScrollTo(0, targetView.getTop() - 100);
        });

        findViewById(R.id.btnMessages).setOnClickListener(v -> {
            startActivity(new Intent(this, com.example.hostelcare.view.chat.ChatActivity.class));
        });

        findViewById(R.id.btnComplaints).setOnClickListener(v -> {
            startActivity(new Intent(this, ComplaintsActivity.class));
        });

        findViewById(R.id.searchBar).setOnClickListener(v -> {
            startActivity(new Intent(this, HostelListActivity.class));
        });

        findViewById(R.id.btnFilter).setOnClickListener(v -> {
            Intent intent = new Intent(this, HostelListActivity.class);
            intent.putExtra("openFilter", true);
            startActivity(intent);
        });

        findViewById(R.id.btnSeeAllTopHostels).setOnClickListener(v -> {
            startActivity(new Intent(this, HostelListActivity.class));
        });

        findViewById(R.id.btnNotification).setOnClickListener(v -> {
            showDummyNotification();
        });
    }

    private void showDummyNotification() {
        View badge = findViewById(R.id.notificationBadge);
        badge.setVisibility(View.VISIBLE);
        
        Snackbar.make(findViewById(R.id.nestedScrollView),
            "📢 New Notice: Morning water tanker arriving at 7:30 AM",
            Snackbar.LENGTH_LONG)
            .setAction("OK", v -> badge.setVisibility(View.GONE))
            .show();
    }

    private void setupBottomNav() {
        NavigationHelper.setupBottomNav(this, R.id.nav_home);
    }

    private void setupTopHostels() {
        RecyclerView rv = findViewById(R.id.rvTopHostels);
        rv.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        
        guestViewModel.getTopHostels().observe(this, hostels -> {
            if (hostels != null) {
                rv.setAdapter(new HostelAdapter(hostels, hostel -> {
                    Intent intent = new Intent(this, HostelDetailActivity.class);
                    intent.putExtra("hostel", hostel);
                    startActivity(intent);
                }));
            }
        });
    }

    private void setupCities() {
        RecyclerView rv = findViewById(R.id.rvCities);
        List<City> cities = new ArrayList<>();
        cities.add(new City("Kathmandu", 68, R.drawable.ic_city));
        cities.add(new City("Pokhara", 39, R.drawable.ic_city));
        cities.add(new City("Lalitpur", 45, R.drawable.ic_city));
        cities.add(new City("Bhaktapur", 12, R.drawable.ic_city));
        cities.add(new City("Biratnagar", 14, R.drawable.ic_city));
        cities.add(new City("Butwal", 11, R.drawable.ic_city));
        cities.add(new City("Chitwan", 18, R.drawable.ic_city));
        cities.add(new City("Dharan", 9, R.drawable.ic_city));

        rv.setLayoutManager(new GridLayoutManager(this, 4));
        rv.setAdapter(new CityAdapter(cities, city -> {
            Intent intent = new Intent(this, HostelListActivity.class);
            intent.putExtra("city", city.getName());
            startActivity(intent);
        }));
    }

    private void setupBookings() {
        RecyclerView rv = findViewById(R.id.rvBookings);
        rv.setLayoutManager(new LinearLayoutManager(this));
        
        String token = sessionManager.getAuthToken();
        if (token != null) {
            guestViewModel.getBookings(token).observe(this, bookings -> {
                if (bookings != null) {
                    rv.setAdapter(new BookingAdapter(bookings));
                }
            });
        }
    }
}