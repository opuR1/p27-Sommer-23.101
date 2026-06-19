package com.example.p26_sommer_23101;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CallActivity extends AppCompatActivity {

    private TextView tvCallDriverName;
    private ImageView ivCallDriverAvatar;
    private ImageView btnCallEnd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_call);

        tvCallDriverName = findViewById(R.id.tvCallDriverName);
        ivCallDriverAvatar = findViewById(R.id.ivCallDriverAvatar);
        btnCallEnd = findViewById(R.id.btnCallEnd);

        String driverName = getIntent().getStringExtra("driver_name");
        int driverAvatar = getIntent().getIntExtra("driver_avatar", R.drawable.profile);

        if (driverName != null && !driverName.isEmpty()) {
            tvCallDriverName.setText(driverName);
        }

        if (ivCallDriverAvatar != null) {
            ivCallDriverAvatar.setImageResource(driverAvatar);
        }

        if (btnCallEnd != null) {
            btnCallEnd.setOnClickListener(v -> finish());
        }
    }
}