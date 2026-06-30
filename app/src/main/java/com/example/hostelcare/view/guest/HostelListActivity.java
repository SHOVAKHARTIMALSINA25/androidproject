package com.example.hostelcare.view.guest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelcare.R;
import com.example.hostelcare.util.NavigationHelper;
import com.example.hostelcare.model.Hostel;
import com.example.hostelcare.view.adapter.HostelAdapter;
import java.util.ArrayList;
import java.util.List;

public class HostelListActivity extends AppCompatActivity {

    private List<Hostel> allHostels = new ArrayList<>();
    private HostelAdapter adapter;
    private String selectedCity = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hostel_list);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvHostels);
        selectedCity = getIntent().getStringExtra("city");
        boolean openFilter = getIntent().getBooleanExtra("openFilter", false);

        // Mock data
        allHostels.add(new Hostel("Kopundole Premium Girls Hostel", "Kopundole, Lalitpur", 4.9, 87, 18000, 2, "Premium", "Girls", true, "Generator", "Solar", "100 Mbps", "Modern amenities."));
        allHostels.add(new Hostel("New Baneshwor Premium Hostel", "New Baneshwor, Kathmandu", 4.8, 124, 14000, 3, "Top Rated", "Boys", true, "2-4 hrs/day", "Tank", "80 Mbps", "Best for students."));
        allHostels.add(new Hostel("Lakeside Comfort Hostel", "Lakeside, Pokhara", 4.6, 652, 11000, 1, "Top Rated", "Mixed", true, "1-2 hrs/day", "Spring", "60 Mbps", "Lake view."));
        allHostels.add(new Hostel("Bagbazar Heights", "Bagbazar, Kathmandu", 4.7, 210, 16000, 4, "Popular", "Mixed", true, "Full Backup", "Tanker", "150 Mbps", "Central location."));
        allHostels.add(new Hostel("Biratnagar Boys Home", "Biratnagar", 4.3, 45, 9000, 10, "Affordable", "Boys", false, "None", "Boring", "20 Mbps", "Budget friendly."));
        
        adapter = new HostelAdapter(new ArrayList<>(allHostels), hostel -> {
            Intent intent = new Intent(this, HostelDetailActivity.class);
            intent.putExtra("hostel", hostel);
            startActivity(intent);
        });
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        applyFilters();

        if (openFilter) {
            android.widget.Toast.makeText(this, "Filters drawer opening...", android.widget.Toast.LENGTH_SHORT).show();
        }

        setupCityButtons();

        android.widget.EditText etSearch = findViewById(R.id.etSearch);
        if (etSearch != null) {
            etSearch.addTextChangedListener(new android.text.TextWatcher() {
                @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
                @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                    applyFilters();
                }
                @Override public void afterTextChanged(android.text.Editable s) {}
            });
        }

        NavigationHelper.setupBottomNav(this, R.id.nav_search);
    }

    private void setupCityButtons() {
        findViewById(R.id.btnCityAll).setOnClickListener(v -> {
            selectedCity = null;
            updateCityButtonStyles();
            applyFilters();
        });
        findViewById(R.id.btnCityKathmandu).setOnClickListener(v -> {
            selectedCity = "Kathmandu";
            updateCityButtonStyles();
            applyFilters();
        });
        findViewById(R.id.btnCityLalitpur).setOnClickListener(v -> {
            selectedCity = "Lalitpur";
            updateCityButtonStyles();
            applyFilters();
        });
        findViewById(R.id.btnCityPokhara).setOnClickListener(v -> {
            selectedCity = "Pokhara";
            updateCityButtonStyles();
            applyFilters();
        });
        findViewById(R.id.btnCityBiratnagar).setOnClickListener(v -> {
            selectedCity = "Biratnagar";
            updateCityButtonStyles();
            applyFilters();
        });

        updateCityButtonStyles();
    }

    private void updateCityButtonStyles() {
        int activeBg = R.drawable.bg_blue_button;
        int inactiveBg = R.drawable.bg_search_dark;
        int white = androidx.core.content.ContextCompat.getColor(this, R.color.white);
        int gray = androidx.core.content.ContextCompat.getColor(this, R.color.text_gray);

        TextView btnAll = findViewById(R.id.btnCityAll);
        TextView btnKtm = findViewById(R.id.btnCityKathmandu);
        TextView btnLal = findViewById(R.id.btnCityLalitpur);
        TextView btnPok = findViewById(R.id.btnCityPokhara);
        TextView btnBir = findViewById(R.id.btnCityBiratnagar);

        btnAll.setBackgroundResource(selectedCity == null ? activeBg : inactiveBg);
        btnAll.setTextColor(selectedCity == null ? white : gray);

        btnKtm.setBackgroundResource("Kathmandu".equals(selectedCity) ? activeBg : inactiveBg);
        btnKtm.setTextColor("Kathmandu".equals(selectedCity) ? white : gray);

        btnLal.setBackgroundResource("Lalitpur".equals(selectedCity) ? activeBg : inactiveBg);
        btnLal.setTextColor("Lalitpur".equals(selectedCity) ? white : gray);

        btnPok.setBackgroundResource("Pokhara".equals(selectedCity) ? activeBg : inactiveBg);
        btnPok.setTextColor("Pokhara".equals(selectedCity) ? white : gray);

        btnBir.setBackgroundResource("Biratnagar".equals(selectedCity) ? activeBg : inactiveBg);
        btnBir.setTextColor("Biratnagar".equals(selectedCity) ? white : gray);
    }

    private void applyFilters() {
        android.widget.EditText etSearch = findViewById(R.id.etSearch);
        String searchText = etSearch.getText().toString().toLowerCase();

        List<Hostel> filteredList = new ArrayList<>();
        for (Hostel item : allHostels) {
            boolean matchesSearch = item.getName().toLowerCase().contains(searchText) || 
                                    item.getLocation().toLowerCase().contains(searchText);
            boolean matchesCity = (selectedCity == null) || item.getLocation().contains(selectedCity);

            if (matchesSearch && matchesCity) {
                filteredList.add(item);
            }
        }
        adapter.updateList(filteredList);
        
        TextView tvCount = findViewById(R.id.tvResultCount);
        if (selectedCity == null) {
            tvCount.setText(filteredList.size() + " hostels found across Nepal");
        } else {
            tvCount.setText(filteredList.size() + " hostels found in " + selectedCity);
        }
    }
}