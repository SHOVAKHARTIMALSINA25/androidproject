package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;

public class Resident {
    @SerializedName("id")
    private int id;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("college")
    private String college;
    
    @SerializedName("room_number")
    private String roomNumber;
    
    @SerializedName("phone")
    private String phone;
    
    @SerializedName("checkout_date")
    private String checkoutDate;
    
    @SerializedName("is_paid")
    private boolean isPaid;

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCollege() { return college; }
    public String getRoomNumber() { return roomNumber; }
    public String getPhone() { return phone; }
    public String getCheckoutDate() { return checkoutDate; }
    public boolean isPaid() { return isPaid; }
}