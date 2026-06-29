package com.example.hostelcare.model;

public class Booking {
    private String hostelName;
    private String location;
    private String status; // Approved, Pending, Rejected
    private String date;
    private int price;
    private String message; // Optional (e.g., "Hostel Full")

    public Booking(String hostelName, String location, String status, String date, int price, String message) {
        this.hostelName = hostelName;
        this.location = location;
        this.status = status;
        this.date = date;
        this.price = price;
        this.message = message;
    }

    public String getHostelName() { return hostelName; }
    public String getLocation() { return location; }
    public String getStatus() { return status; }
    public String getDate() { return date; }
    public int getPrice() { return price; }
    public String getMessage() { return message; }
}