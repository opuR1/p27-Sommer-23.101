package com.example.p26_sommer_23101;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvTransactions;
    private TransactionAdapter transactionAdapter;
    private TextView tvBalance;
    private ImageView btnTrack, btnHome, btnProfile, btnCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCard = findViewById(R.id.btn_card);
        btnHome = findViewById(R.id.btn_home);
        btnProfile = findViewById(R.id.btn_profile);
        btnTrack = findViewById(R.id.btn_track);
        rvTransactions = findViewById(R.id.rvTransactions);
        tvBalance = findViewById(R.id.tvBalance);

        transactionAdapter = new TransactionAdapter();
        rvTransactions.setLayoutManager(new LinearLayoutManager(this));
        rvTransactions.setAdapter(transactionAdapter);

        btnCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CardActivity.class);
                startActivity(intent);
            }
        });

        btnTrack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, TrackActivity.class);
                startActivity(intent);
            }
        });
        btnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                startActivity(intent);
            }
        });
        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });

        addManualTransactions();
        updateBalance();
    }

    private void addManualTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("-N3,000.00", "Delivery fee", "July 7, 2022"));
        transactions.add(new Transaction("N2,000.00", "Lalalalala", "July 4, 2022"));
        transactions.add(new Transaction("-N3,000.00", "Third Delivery", "July 1, 2022"));
        transactions.add(new Transaction("N1,000.00", "Another One", "June 27, 2022"));
        transactions.add(new Transaction("N2,500.00", "Experts Are The Best", "June 23, 2022"));
        transactions.add(new Transaction("-N3,000.00", "Delivery fee", "June 17, 2022"));
        transactionAdapter.setTransactions(transactions);
    }

    private void updateBalance() {
        double balance = 0;
        for (Transaction transaction : transactionAdapter.getTransactions()) {
            String amountStr = transaction.getAmount().replace("N", "").replace(",", "").trim();
            try {
                double amount = Double.parseDouble(amountStr);
                balance += amount;
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        String balanceStr = String.format("N%,.2f", balance).replace(".", ":");
        tvBalance.setText(balanceStr);
    }

    public void addNewTransaction(String amount, String description, String date) {
        Transaction newTransaction = new Transaction(amount, description, date);
        transactionAdapter.addTransaction(newTransaction);
        updateBalance();
    }
}