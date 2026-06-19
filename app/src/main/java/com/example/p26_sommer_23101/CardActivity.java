package com.example.p26_sommer_23101;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Random;

public class CardActivity extends AppCompatActivity {

    private ImageView btnBack;
    private RelativeLayout layoutWallet, layoutCard;
    private RadioButton radioWallet, radioCard;
    private LinearLayout cardsContainer;
    private Button btnAddCard, btnProceed;

    private ArrayList<Card> cardsList = new ArrayList<>();
    private int selectedCardPosition = -1;

    private RadioGroup cardsRadioGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_card);

        initViews();
        setupListeners();
        addInitialCards();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btn_back);
        layoutWallet = findViewById(R.id.layoutWallet);
        layoutCard = findViewById(R.id.layoutCard);
        radioWallet = findViewById(R.id.radioWallet);
        radioCard = findViewById(R.id.radioCard);
        cardsContainer = findViewById(R.id.cardsContainer);
        btnAddCard = findViewById(R.id.btnAddCard);
        btnProceed = findViewById(R.id.btnProceed);
    }

    private void setupListeners() {

        btnBack.setOnClickListener(v -> finish());

        // Wallet
        layoutWallet.setOnClickListener(v -> {
            selectPayment(false);
        });

        // Card
        layoutCard.setOnClickListener(v -> {
            selectPayment(true);
        });

        btnAddCard.setOnClickListener(v -> addNewCard());

        btnProceed.setOnClickListener(v -> {
            if (radioWallet.isChecked()) {
                Toast.makeText(this, "Wallet selected", Toast.LENGTH_SHORT).show();
            } else if (radioCard.isChecked()) {
                if (selectedCardPosition != -1) {
                    Toast.makeText(this,
                            "Card: " + cardsList.get(selectedCardPosition).getCardNumber(),
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, "Выберите карту", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    private void selectPayment(boolean isCard) {

        radioCard.setChecked(isCard);
        radioWallet.setChecked(!isCard);

        if (isCard) {
            cardsContainer.setVisibility(View.VISIBLE);

            if (cardsList.isEmpty()) {
                btnAddCard.setVisibility(View.VISIBLE);
            } else {
                btnAddCard.setVisibility(View.GONE);
                updateCardsDisplay();
            }

        } else {
            cardsContainer.setVisibility(View.GONE);
            btnAddCard.setVisibility(View.GONE);
            selectedCardPosition = -1;
        }
    }

    private void addInitialCards() {
        cardsList.add(new Card("******** 3323"));
        cardsList.add(new Card("******** 1547"));
    }

    private void addNewCard() {
        int lastDigits = new Random().nextInt(9000) + 1000;
        String cardNumber = "******** " + lastDigits;

        cardsList.add(new Card(cardNumber));

        updateCardsDisplay();
        btnAddCard.setVisibility(View.GONE);

        Toast.makeText(this, "Card added: " + cardNumber, Toast.LENGTH_SHORT).show();
    }

    private void updateCardsDisplay() {
        cardsContainer.removeAllViews();

        cardsRadioGroup = new RadioGroup(this);
        cardsRadioGroup.setOrientation(LinearLayout.VERTICAL);

        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < cardsList.size(); i++) {
            Card card = cardsList.get(i);
            final int position = i;

            View cardView = inflater.inflate(R.layout.card_item, cardsRadioGroup, false);
            RadioButton radioButton = cardView.findViewById(R.id.radioCardItem);
            TextView tvCardNumber = cardView.findViewById(R.id.tvCardNumber);
            ImageView btnDelete = cardView.findViewById(R.id.btnDeleteCard);

            tvCardNumber.setText(card.getCardNumber());

            radioButton.setOnCheckedChangeListener((buttonView, isChecked) -> {
                if (isChecked) {
                    selectedCardPosition = position;
                }
            });

            if (selectedCardPosition == position) {
                radioButton.setChecked(true);
            }

            btnDelete.setOnClickListener(v -> {
                if (cardsList.size() > 1) {
                    cardsList.remove(position);

                    if (selectedCardPosition == position) {
                        selectedCardPosition = -1;
                    } else if (selectedCardPosition > position) {
                        selectedCardPosition--;
                    }

                    updateCardsDisplay();
                }
            });

            cardView.setOnClickListener(v -> radioButton.setChecked(true));

            cardsRadioGroup.addView(cardView);
        }

        cardsContainer.addView(cardsRadioGroup);
    }

    private static class Card {
        private final String cardNumber;

        public Card(String cardNumber) {
            this.cardNumber = cardNumber;
        }

        public String getCardNumber() {
            return cardNumber;
        }
    }
}