package com.example.p26_sommer_23101;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class HomeActivity extends AppCompatActivity {

    private LinearLayout cardCustomerCare, cardSendPackage, cardFundWallet, cardChats;

    private TextView tvTitleCustomer, tvDescCustomer, tvTitlePackage, tvDescPackage;
    private TextView tvTitleWallet, tvDescWallet, tvTitleChats, tvDescChats;
    private ImageView ivIconCustomer, ivIconPackage, ivIconWallet, ivIconChats, btnTrack, btnProfile, btnWallet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        initViews();

        btnWallet = findViewById(R.id.btn_wallet);
        btnProfile = findViewById(R.id.btn_profile);
        btnTrack = findViewById(R.id.btn_track);
        cardCustomerCare.setOnClickListener(v -> selectCard(cardCustomerCare));
        cardSendPackage.setOnClickListener(v -> selectCard(cardSendPackage));
        cardFundWallet.setOnClickListener(v -> selectCard(cardFundWallet));
        cardChats.setOnClickListener(v -> {
            selectCard(cardChats);

            android.content.Intent intent = new android.content.Intent(HomeActivity.this, ChatsActivity.class);
            startActivity(intent);
        });

        btnProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });

        btnWallet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

        btnTrack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HomeActivity.this, TrackActivity.class);
                startActivity(intent);
            }
        });
    }

    private void initViews() {
        cardCustomerCare = findViewById(R.id.cardCustomerCare);
        cardSendPackage = findViewById(R.id.cardSendPackage);
        cardFundWallet = findViewById(R.id.cardFundWallet);
        cardChats = findViewById(R.id.cardChats);

        tvTitleCustomer = findViewById(R.id.tvTitleCustomer);
        tvDescCustomer = findViewById(R.id.tvDescCustomer);
        tvTitlePackage = findViewById(R.id.tvTitlePackage);
        tvDescPackage = findViewById(R.id.tvDescPackage);
        tvTitleWallet = findViewById(R.id.tvTitleWallet);
        tvDescWallet = findViewById(R.id.tvDescWallet);
        tvTitleChats = findViewById(R.id.tvTitleChats);
        tvDescChats = findViewById(R.id.tvDescChats);

        ivIconCustomer = findViewById(R.id.ivIconCustomer);
        ivIconPackage = findViewById(R.id.ivIconPackage);
        ivIconWallet = findViewById(R.id.ivIconWallet);
        ivIconChats = findViewById(R.id.ivIconChats);
    }

    private void selectCard(LinearLayout selectedCard) {
        resetCardState(cardCustomerCare, tvTitleCustomer, tvDescCustomer, ivIconCustomer, R.drawable.ic_callcenter);
        resetCardState(cardSendPackage, tvTitlePackage, tvDescPackage, ivIconPackage, R.drawable.ic_package);
        resetCardState(cardFundWallet, tvTitleWallet, tvDescWallet, ivIconWallet, R.drawable.ic_bottom_wallet);
        resetCardState(cardChats, tvTitleChats, tvDescChats, ivIconChats, R.drawable.ic_chat);

        selectedCard.setBackgroundResource(R.drawable.bg_card_blue);

        if (selectedCard == cardCustomerCare) {
            setCardContentColor(tvTitleCustomer, tvDescCustomer, ivIconCustomer, Color.WHITE, Color.parseColor("#E0E0E0"), R.drawable.ic_callcenter_active);
        } else if (selectedCard == cardSendPackage) {
            setCardContentColor(tvTitlePackage, tvDescPackage, ivIconPackage, Color.WHITE, Color.parseColor("#E0E0E0"), R.drawable.ic_package);
        } else if (selectedCard == cardFundWallet) {
            setCardContentColor(tvTitleWallet, tvDescWallet, ivIconWallet, Color.WHITE, Color.parseColor("#E0E0E0"), R.drawable.ic_bottom_wallet_active);
        } else if (selectedCard == cardChats) {
            setCardContentColor(tvTitleChats, tvDescChats, ivIconChats, Color.WHITE, Color.parseColor("#E0E0E0"), R.drawable.ic_chat_active);
        }
    }

    private void resetCardState(LinearLayout card, TextView title, TextView desc, ImageView icon, int defaultIconRes) {
        card.setBackgroundResource(R.drawable.bg_card_gray);
        int defaultTitleColor = ContextCompat.getColor(this, R.color.blue);
        int defaultDescColor = Color.parseColor("#757575");
        setCardContentColor(title, desc, icon, defaultTitleColor, defaultDescColor, defaultIconRes);
    }

    private void setCardContentColor(TextView title, TextView desc, ImageView icon, int titleColor, int descColor, int iconResId) {
        title.setTextColor(titleColor);
        desc.setTextColor(descColor);
        icon.setImageResource(iconResId);
    }
}