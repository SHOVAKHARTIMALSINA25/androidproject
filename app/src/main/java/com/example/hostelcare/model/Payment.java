package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;

public class Payment {
    @SerializedName("id")
    private int id;
    
    @SerializedName("resident_name")
    private String residentName;
    
    @SerializedName("amount")
    private double amount;
    
    @SerializedName("payment_date")
    private String paymentDate;
    
    @SerializedName("method")
    private String method; // e.g., "eSewa", "Cash"
    
    @SerializedName("status")
    private String status;

    public int getId() { return id; }
    public String getResidentName() { return residentName; }
    public double getAmount() { return amount; }
    public String getPaymentDate() { return paymentDate; }
    public String getMethod() { return method; }
    public String getStatus() { return status; }
}