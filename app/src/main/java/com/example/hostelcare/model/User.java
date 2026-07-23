package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;

public class User {
    @SerializedName("id")
    private int id;
    
    @SerializedName("name")
    private String name;
    
    @SerializedName("email")
    private String email;
    
    @SerializedName("role")
    private String role; // "owner" or "guest"
    
    @SerializedName("hostel_id")
    private Integer hostelId;
    
    @SerializedName("phone")
    private String phone;
    
    @SerializedName("address")
    private String address;

    @SerializedName("hostel_name")
    private String hostelName;

    @SerializedName("hostel_logo")
    private String hostelLogo;

    @SerializedName("city")
    private String city;

    @SerializedName("description")
    private String description;

    @SerializedName("hostel_type")
    private String hostelType;

    @SerializedName("created_at")
    private String createdAt;

    @SerializedName("total_rooms")
    private int totalRooms;

    @SerializedName("occupancy")
    private String occupancy;

    public User() {}

    public User(int id, String name, String email, String role, Integer hostelId) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.hostelId = hostelId;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Integer getHostelId() { return hostelId; }
    public void setHostelId(Integer hostelId) { this.hostelId = hostelId; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getHostelName() { return hostelName; }
    public void setHostelName(String hostelName) { this.hostelName = hostelName; }

    public String getHostelLogo() { return hostelLogo; }
    public void setHostelLogo(String hostelLogo) { this.hostelLogo = hostelLogo; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getHostelType() { return hostelType; }
    public void setHostelType(String hostelType) { this.hostelType = hostelType; }

    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

    public int getTotalRooms() { return totalRooms; }
    public void setTotalRooms(int totalRooms) { this.totalRooms = totalRooms; }

    public String getOccupancy() { return occupancy; }
    public void setOccupancy(String occupancy) { this.occupancy = occupancy; }
}
