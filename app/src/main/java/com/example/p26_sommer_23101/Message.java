package com.example.p26_sommer_23101;

public class Message {
    private String text;
    private boolean isMine; // true - user, false - driver

    public Message(String text, boolean isMine) {
        this.text = text;
        this.isMine = isMine;
    }

    public String getText() { return text; }
    public boolean isMine() { return isMine; }
}