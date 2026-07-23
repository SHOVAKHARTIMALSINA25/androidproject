package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

public class Hostel implements Serializable {
    @SerializedName("id")
    private int id;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("location")
    private String location;
    
    @SerializedName("rating")
    private double rating;
    
    @SerializedName("reviews")
    private int reviews;
    
    @SerializedName("price")
    private int price;
    
    @SerializedName("available_rooms")
    private int availableRooms;
    
    @SerializedName("tag")
    private String tag;
    
    @SerializedName("gender")
    private String gender;
    
    @SerializedName("is_verified")
    private boolean isVerified;
    
    @SerializedName("power_info")
    private String powerInfo;
    
    @SerializedName("water_info")
    private String waterInfo;
    
    @SerializedName("wifi_info")
    private String wifiInfo;
    
    @SerializedName("description")
    private String description;

    public Hostel() {}

    public Hostel(String name, String location, double rating, int reviews, int price, int availableRooms, String tag, String gender, boolean isVerified, String powerInfo, String waterInfo, String wifiInfo, String description) {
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

    public int getId() { return id; }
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