package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;

public class Complaint {
    @SerializedName("id")
    private int id;
    
    @SerializedName("title")
    private String title;
    
    @SerializedName("description")
    private String description;
    
    @SerializedName("status")
    private String status; // "pending", "resolved"
    
    @SerializedName("created_at")
    private String createdAt;
    
    @SerializedName("student_name")
    private String studentName;

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getCreatedAt() { return createdAt; }
    public String getStudentName() { return studentName; }
}