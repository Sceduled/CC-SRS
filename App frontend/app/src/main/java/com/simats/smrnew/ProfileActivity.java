package com.simats.smrnew;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        
        DatabaseHelper db = new DatabaseHelper(this);
        String email = getSharedPreferences("SimatsPrefs", MODE_PRIVATE).getString("loggedInEmail", "unknown@simats.com");
        String[] userDetails = db.getUserDetails(email);
        
        TextView tvName = findViewById(R.id.tvName);
        TextView tvEmail = findViewById(R.id.tvEmail);
        TextView tvAvatar = findViewById(R.id.tvAvatar);
        
        tvName.setText(userDetails[0]);
        tvEmail.setText(userDetails[1]);
        if (userDetails[0] != null && !userDetails[0].isEmpty()) {
            tvAvatar.setText(String.valueOf(userDetails[0].charAt(0)).toUpperCase());
        }

        findViewById(R.id.navHome).setOnClickListener(v -> finish());
        
        findViewById(R.id.navQuick).setOnClickListener(v -> {
            startActivity(new Intent(this, QuickAccessActivity.class));
            finish();
        });
        
        findViewById(R.id.navHistory).setOnClickListener(v -> {
            startActivity(new Intent(this, HistoryActivity.class));
            finish();
        });

        Button btnLogout = findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {
            getSharedPreferences("SimatsPrefs", MODE_PRIVATE).edit().clear().apply();
            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        });
    }
}
