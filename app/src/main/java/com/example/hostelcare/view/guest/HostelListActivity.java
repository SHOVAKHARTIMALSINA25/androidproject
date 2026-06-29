package com.example.hostelcare.view.guest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hostelcare.R;
import com.example.hostelcare.model.Hostel;
import com.example.hostelcare.view.adapter.HostelAdapter;
import java.util.ArrayList;
import java.util.List;

public class HostelListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hostel_list);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        RecyclerView rv = findViewById(R.id.rvHostels);
        String cityFilter = getIntent().getStringExtra("city");
        boolean openFilter = getIntent().getBooleanExtra("openFilter", false);

        List<Hostel> hostels = new ArrayList<>();
        // Mock data
        hostels.add(new Hostel("Kopundole Premium Girls Hostel", "Kopundole, Lalitpur", 4.9, 87, 18000, 2, "Premium", "Girls", true, "Generator", "Solar", "100 Mbps", "Modern amenities."));
        hostels.add(new Hostel("New Baneshwor Premium Hostel", "New Baneshwor, Kathmandu", 4.8, 124, 14000, 3, "Top Rated", "Boys", true, "2-4 hrs/day", "Tank", "80 Mbps", "Best for students."));
        hostels.add(new Hostel("Lakeside Comfort Hostel", "Lakeside, Pokhara", 4.6, 652, 11000, 1, "Top Rated", "Mixed", true, "1-2 hrs/day", "Spring", "60 Mbps", "Lake view."));
        hostels.add(new Hostel("Bagbazar Heights", "Bagbazar, Kathmandu", 4.7, 210, 16000, 4, "Popular", "Mixed", true, "Full Backup", "Tanker", "150 Mbps", "Central location."));
        hostels.add(new Hostel("Biratnagar Boys Home", "Biratnagar", 4.3, 45, 9000, 10, "Affordable", "Boys", false, "None", "Boring", "20 Mbps", "Budget friendly."));
        
        List<Hostel> displayList = new ArrayList<>();
        if (cityFilter != null) {
            for (Hostel h : hostels) {
                if (h.getLocation().contains(cityFilter)) {
                    displayList.add(h);
                }
            }
            ((TextView) findViewById(R.id.tvResultCount)).setText(displayList.size() + " hostels found in " + cityFilter);
        } else {
            displayList.addAll(hostels);
            ((TextView) findViewById(R.id.tvResultCount)).setText(displayList.size() + " hostels found across Nepal");
        }

        if (openFilter) {
            // Show a Toast or Dialog for filters
            android.widget.Toast.makeText(this, "Filters drawer opening...", android.widget.Toast.LENGTH_SHORT).show();
        }

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(new HostelAdapter(displayList, hostel -> {
            Intent intent = new Intent(this, HostelDetailActivity.class);
            intent.putExtra("hostel", hostel);
            startActivity(intent);
        }));
    }
}