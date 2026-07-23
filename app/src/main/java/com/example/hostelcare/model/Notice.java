package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;

public class Notice {
    @SerializedName("id")
    private int id;
    
    @SerializedName("title")
    private String title;
    
    @SerializedName("content")
    private String content;
    
    @SerializedName("type")
    private String type; // e.g., "IMPORTANT", "URGENT", "GENERAL"
    
    @SerializedName("created_at")
    private String createdAt;

    public Notice() {}

    public Notice(String title, String content, String type) {
        this.title = title;
        this.content = content;
        this.type = type;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getContent() { return content; }
    public String getType() { return type; }
    public String getCreatedAt() { return createdAt; }
}