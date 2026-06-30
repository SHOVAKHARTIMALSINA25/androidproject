package com.example.hostelcare.view.guest;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hostelcare.R;
import com.example.hostelcare.util.NavigationHelper;

public class ComplaintsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_complaints);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        Spinner spinner = findViewById(R.id.spinnerIssueType);
        String[] issues = {"Water Problem", "WiFi Issue", "Electricity/Power", "Food Quality", "Room Cleaning", "Noise Complaint", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.spinner_item, issues);
        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item);
        spinner.setAdapter(adapter);

        findViewById(R.id.btnSubmitComplaint).setOnClickListener(v -> {
            Toast.makeText(this, "Complaint submitted successfully. We will look into it.", Toast.LENGTH_LONG).show();
            finish();
        });

        NavigationHelper.setupBottomNav(this, R.id.nav_complaints);
    }
}