package com.example.hostelcare.model;

import java.io.Serializable;

public class Hostel implements Serializable {
    private String name;
    private String location;
    private double rating;
    private int reviews;
    private int price;
    private int availableRooms;
    private String tag; // e.g., "Top Rated", "Premium"
    private String gender; // e.g., "Girls", "Boys", "Mixed"
    private boolean isVerified;
    
    private String powerInfo;
    private String waterInfo;
    private String wifiInfo;
    private String description;

    public Hostel(String name, String location, double rating, int reviews, int price, int availableRooms, 
                  String tag, String gender, boolean isVerified, String powerInfo, String waterInfo, 
                  String wifiInfo, String description) {
        this.name = name;
        this.location = location;
        this.rating = rating;
        this.reviews = reviews;
        this.price = price;
        this.availableRooms = availableRooms;
        this.tag = tag;
        this.gender = gender;
        this.isVerified = isVerified;
        this.powerInfo = powerInfo;
        this.waterInfo = waterInfo;
        this.wifiInfo = wifiInfo;
        this.description = description;
    }

    public String getName() { return name; }
    public String getLocation() { return location; }
    public double getRating() { return rating; }
    public int getReviews() { return reviews; }
    public int getPrice() { return price; }
    public int getAvailableRooms() { return availableRooms; }
    public String getTag() { return tag; }
    public String getGender() { return gender; }
    public boolean isVerified() { return isVerified; }
    public String getPowerInfo() { return powerInfo; }
    public String getWaterInfo() { return waterInfo; }
    public String getWifiInfo() { return wifiInfo; }
    public String getDescription() { return description; }
}