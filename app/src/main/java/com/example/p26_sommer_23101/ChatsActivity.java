package com.example.p26_sommer_23101;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ChatsActivity extends AppCompatActivity {

    private ImageView btnBack;
    private EditText etSearchDriver;
    private RecyclerView rvChats;
    private ChatsAdapter adapter;
    private List<DriverChat> originalList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chats);

        btnBack = findViewById(R.id.btn_back);
        etSearchDriver = findViewById(R.id.etSearchDriver);
        rvChats = findViewById(R.id.rvChats);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        originalList = new ArrayList<>();
        originalList.add(new DriverChat("John Joshua", "Thanks for your service", R.drawable.profile, 1));
        originalList.add(new DriverChat("Chinonso James", "Alright, I will be waiting", R.drawable.chinonso_logo, 0));
        originalList.add(new DriverChat("Raph Ron", "Thanks for your service", R.drawable.raph_logo, 5));
        originalList.add(new DriverChat("Joy Ezekiel", "Thanks for your service", R.drawable.joy1_logo, 0));
        originalList.add(new DriverChat("Joy Ezekiel", "Thanks for your service", R.drawable.joy2_logo, 1));

        adapter = new ChatsAdapter(new ArrayList<>(originalList));
        rvChats.setLayoutManager(new LinearLayoutManager(this));
        rvChats.setAdapter(adapter);

        etSearchDriver.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int afternoon) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filter(String text) {
        List<DriverChat> filteredList = new ArrayList<>();
        for (DriverChat item : originalList) {
            if (item.getName().toLowerCase().contains(text.toLowerCase())) {
                filteredList.add(item);
            }
        }
        adapter.updateList(filteredList);
    }
}