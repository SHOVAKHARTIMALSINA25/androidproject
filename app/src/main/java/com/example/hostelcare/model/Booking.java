package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;

public class Booking {
    @SerializedName("id")
    private int id;

    @SerializedName("hostel_name")
    private String hostelName;
    
    @SerializedName("location")
    private String location;
    
    @SerializedName("status")
    private String status; // Approved, Pending, Rejected
    
    @SerializedName("date")
    private String date;
    
    @SerializedName("price")
    private int price;
    
    @SerializedName("message")
    private String message;
    
    @SerializedName("guest_name")
    private String guestName;
    
    @SerializedName("room_number")
    private String roomNumber;

    public int getId() { return id; }
    public String getHostelName() { return hostelName; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
    public String getDate() { return date; }
    public int getPrice() { return price; }
    public String getMessage() { return message; }
    public String getGuestName() { return guestName; }
    public String getRoomNumber() { return roomNumber; }
}
