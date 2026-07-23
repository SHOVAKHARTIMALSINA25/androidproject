package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;

public class ChatThread {
    @SerializedName("id")
    private int id;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("last_message")
    private String lastMessage;
    
    @SerializedName("last_message_time")
    private String lastMessageTime;
    
    @SerializedName("room_number")
    private String roomNumber;
    
    @SerializedName("unread_count")
    private int unreadCount;

    public int getId() { return id; }
    public String getName() { return name; }
    public String getLastMessage() { return lastMessage; }
    public String getLastMessageTime() { return lastMessageTime; }
    public String getRoomNumber() { return roomNumber; }
    public int getUnreadCount() { return unreadCount; }
}