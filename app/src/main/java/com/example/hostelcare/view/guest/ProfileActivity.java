package com.example.hostelcare.view.guest;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hostelcare.R;
import com.example.hostelcare.util.NavigationHelper;

public class ProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        
        // Setup logout or other buttons if needed
        NavigationHelper.setupBottomNav(this, R.id.nav_profile);
    }
}