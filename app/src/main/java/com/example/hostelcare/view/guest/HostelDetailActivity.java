package com.example.hostelcare.view.guest;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hostelcare.R;
import com.example.hostelcare.model.Hostel;

public class HostelDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hostel_detail);

        Hostel hostel = (Hostel) getIntent().getSerializableExtra("hostel");
        if (hostel == null) {
            finish();
            return;
        }

        findViewById(R.id.btnBackDetail).setOnClickListener(v -> finish());

        ((TextView) findViewById(R.id.tvHostelNameDetail)).setText(hostel.getName());
        ((TextView) findViewById(R.id.tvLocationDetail)).setText("📍 " + hostel.getLocation());
        ((TextView) findViewById(R.id.tvRatingDetail)).setText(String.valueOf(hostel.getRating()));
        ((TextView) findViewById(R.id.tvPriceDetail)).setText(String.format("%,d", hostel.getPrice()));
        ((TextView) findViewById(R.id.tvPowerDetail)).setText(hostel.getPowerInfo());
        ((TextView) findViewById(R.id.tvWaterDetail)).setText(hostel.getWaterInfo());
        ((TextView) findViewById(R.id.tvWifiDetail)).setText(hostel.getWifiInfo());
        ((TextView) findViewById(R.id.tvDescriptionDetail)).setText(hostel.getDescription());

        findViewById(R.id.btnBookNowTop).setOnClickListener(v -> {
            Intent intent = new Intent(this, BookingRequestActivity.class);
            intent.putExtra("hostel", hostel);
            startActivity(intent);
        });

        findViewById(R.id.btnChat).setOnClickListener(v -> {
            Intent intent = new Intent(this, com.example.hostelcare.view.chat.ChatActivity.class);
            intent.putExtra("hostelName", hostel.getName());
            startActivity(intent);
        });

        findViewById(R.id.btnCall).setOnClickListener(v -> {
            Intent intent = new Intent(android.content.Intent.ACTION_DIAL);
            intent.setData(android.net.Uri.parse("tel:9800000000")); // Placeholder number
            startActivity(intent);
        });
    }
}