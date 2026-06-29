package com.example.hostelcare.view.guest;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hostelcare.R;
import com.example.hostelcare.model.Hostel;

public class BookingRequestActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking_request);

        Hostel hostel = (Hostel) getIntent().getSerializableExtra("hostel");
        if (hostel == null) {
            finish();
            return;
        }

        findViewById(R.id.btnBackBooking).setOnClickListener(v -> finish());

        ((TextView) findViewById(R.id.tvHeaderHostelName)).setText(hostel.getName());
        ((TextView) findViewById(R.id.tvBookingForName)).setText(hostel.getName());
        ((TextView) findViewById(R.id.tvBookingForLocation)).setText(hostel.getLocation());
        ((TextView) findViewById(R.id.tvAvailableBooking)).setText(String.valueOf(hostel.getAvailableRooms()));

        findViewById(R.id.btnSubmitBooking).setOnClickListener(v -> {
            Toast.makeText(this, "Booking Request Submitted Successfully!", Toast.LENGTH_LONG).show();
            finish();
        });
    }
}