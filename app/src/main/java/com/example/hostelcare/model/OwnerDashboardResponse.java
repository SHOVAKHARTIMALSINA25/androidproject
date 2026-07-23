package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class OwnerDashboardResponse {
    @SerializedName("hostel_name")
    private String hostelName;
    
    @SerializedName("hostel_image")
    private String hostelImage;

    @SerializedName("hostel_address")
    private String hostelAddress;

    @SerializedName("hostel_type")
    private String hostelType;

    @SerializedName("gender_type")
    private String genderType;

    @SerializedName("city")
    private String city;

    @SerializedName("province")
    private String province;

    @SerializedName("owner_name")
    private String ownerName;

    @SerializedName("owner_phone")
    private String ownerPhone;

    @SerializedName("owner_email")
    private String ownerEmail;

    @SerializedName("total_rooms")
    private int totalRooms;

    @SerializedName("total_beds")
    private int totalBeds;

    @SerializedName("occupied_beds")
    private int occupiedBeds;

    @SerializedName("available_beds")
    private int availableBeds;

    @SerializedName("reserved_rooms")
    private int reservedRooms;

    @SerializedName("today_checkins")
    private int todayCheckins;

    @SerializedName("today_checkouts")
    private int todayCheckouts;

    @SerializedName("pending_bookings")
    private int pendingBookings;

    @SerializedName("walkin_guests_today")
    private int walkinGuestsToday;

    @SerializedName("pending_complaints")
    private int pendingComplaints;

    @SerializedName("unread_messages")
    private int unreadMessages;

    @SerializedName("pending_payment")
    private String pendingPayment;

    @SerializedName("due_amount")
    private String dueAmount;

    @SerializedName("due_payments")
    private String duePayments;

    @SerializedName("monthly_revenue")
    private String monthlyRevenue;

    @SerializedName("monthly_expenses")
    private String monthlyExpenses;

    @SerializedName("notices_count")
    private int noticesCount;

    @SerializedName("occupancy_percentage")
    private int occupancyPercentage;

    @SerializedName("recent_activities")
    private List<RecentActivity> recentActivities;

    public String getHostelName() { return hostelName; }
    public String getHostelImage() { return hostelImage; }
    public String getHostelAddress() { return hostelAddress; }
    public String getHostelType() { return hostelType; }
    public String getGenderType() { return genderType; }
    public String getCity() { return city; }
    public String getProvince() { return province; }
    public String getOwnerName() { return ownerName; }
    public String getOwnerPhone() { return ownerPhone; }
    public String getOwnerEmail() { return ownerEmail; }
    public int getTotalRooms() { return totalRooms; }
    public int getTotalBeds() { return totalBeds; }
    public int getOccupiedBeds() { return occupiedBeds; }
    public int getAvailableBeds() { return availableBeds; }
    public int getReservedRooms() { return reservedRooms; }
    public int getTodayCheckins() { return todayCheckins; }
    public int getTodayCheckouts() { return todayCheckouts; }
    public int getPendingBookings() { return pendingBookings; }
    public int getWalkinGuestsToday() { return walkinGuestsToday; }
    public int getPendingComplaints() { return pendingComplaints; }
    public int getUnreadMessages() { return unreadMessages; }
    public String getPendingPayment() { return pendingPayment; }
    public String getDueAmount() { return dueAmount; }
    public String getDuePayments() { return duePayments; }
    public String getMonthlyRevenue() { return monthlyRevenue; }
    public String getMonthlyExpenses() { return monthlyExpenses; }
    public int getNoticesCount() { return noticesCount; }
    public int getOccupancyPercentage() { return occupancyPercentage; }
    public List<RecentActivity> getRecentActivities() { return recentActivities; }
}
