package com.example.p26_sommer_23101;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class PackageActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_package);

        ImageView btnBack = findViewById(R.id.btn_back);
        btnBack.setOnClickListener(v -> finish()); // Закрывает Activity

        MaterialButton btnReport = findViewById(R.id.btn_report);
        MaterialButton btnSuccessful = findViewById(R.id.btn_successful);

        btnReport.setOnClickListener(v -> {
            Toast.makeText(this, "Report clicked", Toast.LENGTH_SHORT).show();
        });

        btnSuccessful.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PackageActivity.this, DeliveryActivity.class);
                startActivity(intent);
            }
        });
    }
}