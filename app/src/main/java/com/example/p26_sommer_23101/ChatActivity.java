package com.example.p26_sommer_23101;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ChatActivity extends AppCompatActivity {

    private ImageView btnBack, ivDriverAvatar, btnSendMsg, btnCall;
    private TextView tvDriverName;
    private EditText etMessage;

    private RecyclerView rvMessages;
    private MessagesAdapter adapter;
    private List<Message> messageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        btnCall = findViewById(R.id.btn_call);
        btnBack = findViewById(R.id.btn_back);
        ivDriverAvatar = findViewById(R.id.ivChatDriverAvatar);
        tvDriverName = findViewById(R.id.tvChatDriverName);
        btnSendMsg = findViewById(R.id.btnSendMsg);
        etMessage = findViewById(R.id.etMessage);
        rvMessages = findViewById(R.id.rvMessages);

        if (btnBack != null) {
            btnBack.setOnClickListener(v -> finish());
        }

        String driverName = getIntent().getStringExtra("driver_name");
        int driverAvatar = getIntent().getIntExtra("driver_avatar", R.drawable.profile);

        if (driverName != null) {
            tvDriverName.setText(driverName);
        }
        ivDriverAvatar.setImageResource(driverAvatar);

        messageList = new ArrayList<>();
        messageList.add(new Message("Hello, Please check your phone, I just booked you to deliver my stuff", true));
        messageList.add(new Message("Thank you for contacting me.", false));
        messageList.add(new Message("I am already on my way to the pick up venue.", false));
        messageList.add(new Message("Alright, I wll be waiting", true));

        adapter = new MessagesAdapter(messageList);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);

        layoutManager.setStackFromEnd(true);
        rvMessages.setLayoutManager(layoutManager);
        rvMessages.setAdapter(adapter);

        btnSendMsg.setOnClickListener(v -> {
            String text = etMessage.getText().toString().trim();
            if (!TextUtils.isEmpty(text)) {
                messageList.add(new Message(text, true));
                adapter.notifyItemInserted(messageList.size() - 1);

                etMessage.setText("");
                rvMessages.scrollToPosition(messageList.size() - 1);
            }
        });

        if (btnCall != null) {
            btnCall.setOnClickListener(v -> {
                android.content.Intent callIntent = new android.content.Intent(ChatActivity.this, CallActivity.class);
                callIntent.putExtra("driver_name", driverName);
                callIntent.putExtra("driver_avatar", driverAvatar);
                startActivity(callIntent);
            });
        }
    }
}