package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;

public class RecentActivity {
    @SerializedName("activity")
    private String activity;
    
    @SerializedName("time")
    private String time;

    public String getActivity() { return activity; }
    public String getTime() { return time; }
}