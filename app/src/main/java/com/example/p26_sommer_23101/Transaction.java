package com.example.p26_sommer_23101;

public class Transaction {
    private String amount;
    private String description;
    private String date;

    public Transaction(String amount, String description, String date) {
        this.amount = amount;
        this.description = description;
        this.date = date;
    }

    public String getAmount() {
        return amount;
    }

    public String getDescription() {
        return description;
    }

    public String getDate() {
        return date;
    }

    public boolean isNegative() {
        return amount.startsWith("-");
    }

    public String getFormattedAmount() {
        return amount;
    }
}