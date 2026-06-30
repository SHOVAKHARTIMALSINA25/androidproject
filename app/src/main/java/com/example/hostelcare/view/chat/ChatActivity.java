package com.example.hostelcare.view.chat;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hostelcare.R;
import com.example.hostelcare.util.NavigationHelper;

public class ChatActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        findViewById(R.id.btnBackChat).setOnClickListener(v -> finish());

        EditText etInput = findViewById(R.id.etMessageInput);
        findViewById(R.id.btnSendMessage).setOnClickListener(v -> {
            String msg = etInput.getText().toString().trim();
            if (!msg.isEmpty()) {
                Toast.makeText(this, "Message sent: " + msg, Toast.LENGTH_SHORT).show();
                etInput.setText("");
            }
        });

        NavigationHelper.setupBottomNav(this, R.id.nav_chat);
    }
}