package com.example.p26_sommer_23101;

public class DriverChat {
    private String name;
    private String lastMessage;
    private int avatarResId;
    private int unreadCount;

    public DriverChat(String name, String lastMessage, int avatarResId, int unreadCount) {
        this.name = name;
        this.lastMessage = lastMessage;
        this.avatarResId = avatarResId;
        this.unreadCount = unreadCount;
    }

    public String getName() { return name; }
    public String getLastMessage() { return lastMessage; }
    public int getAvatarResId() { return avatarResId; }
    public int getUnreadCount() { return unreadCount; }
}