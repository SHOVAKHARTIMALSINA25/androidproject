package com.example.hostelcare.model;

public class City {
    private String name;
    private int hostelCount;
    private int iconRes; // Resource ID for the city icon

    public City(String name, int hostelCount, int iconRes) {
        this.name = name;
        this.hostelCount = hostelCount;
        this.iconRes = iconRes;
    }

    public String getName() { return name; }
    public int getHostelCount() { return hostelCount; }
    public int getIconRes() { return iconRes; }
}