package com.example.p26_sommer_23101;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class DeliveryActivity extends AppCompatActivity {

    private ProgressBar progressBar;
    private LinearLayout successContainer;
    private RatingBar ratingBar;
    private EditText etFeedback;
    private Button btnDone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delivery);

        progressBar = findViewById(R.id.progressBar);
        successContainer = findViewById(R.id.successContainer);
        ratingBar = findViewById(R.id.ratingBar);
        etFeedback = findViewById(R.id.etFeedback);
        btnDone = findViewById(R.id.btnDone);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                progressBar.setVisibility(View.GONE);

                successContainer.setVisibility(View.VISIBLE);

                Toast.makeText(DeliveryActivity.this, "Delivery Successful!", Toast.LENGTH_SHORT).show();
            }
        }, 3000);

        btnDone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                float selectedStars = ratingBar.getRating();
                String userReview = etFeedback.getText().toString().trim();

                String message = "Feedback saved! Stars: " + selectedStars + ", Review: " + userReview;
                Toast.makeText(DeliveryActivity.this, message, Toast.LENGTH_LONG).show();
            }
        });
    }
}