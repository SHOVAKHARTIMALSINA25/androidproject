package com.example.hostelcare.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class Room {
    @SerializedName("id")
    private int id;
    
    @SerializedName("room_number")
    private String roomNumber;

    @SerializedName("room_name")
    private String roomName;
    
    @SerializedName("type")
    private String type; // Single, Double, Triple, 4 Bed, Dormitory
    
    @SerializedName("total_capacity")
    private int totalCapacity;
    
    @SerializedName("available_beds")
    private int availableBeds;

    @SerializedName("occupied_beds")
    private int occupiedBeds;

    @SerializedName("has_attached_bathroom")
    private boolean hasAttachedBathroom;

    @SerializedName("is_ac")
    private boolean isAc;

    @SerializedName("furniture")
    private String furniture;

    @SerializedName("description")
    private String description;

    @SerializedName("images")
    private List<String> images;

    @SerializedName("pricing_type")
    private String pricingType; // Daily, Weekly, Monthly, Yearly
    
    @SerializedName("price")
    private double price;

    public Room() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getRoomNumber() { return roomNumber; }
    public void setRoomNumber(String roomNumber) { this.roomNumber = roomNumber; }

    public String getRoomName() { return roomName; }
    public void setRoomName(String roomName) { this.roomName = roomName; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getTotalCapacity() { return totalCapacity; }
    public void setTotalCapacity(int totalCapacity) { this.totalCapacity = totalCapacity; }

    public int getAvailableBeds() { return availableBeds; }
    public void setAvailableBeds(int availableBeds) { this.availableBeds = availableBeds; }

    public int getOccupiedBeds() { return occupiedBeds; }
    public void setOccupiedBeds(int occupiedBeds) { this.occupiedBeds = occupiedBeds; }

    public boolean isHasAttachedBathroom() { return hasAttachedBathroom; }
    public void setHasAttachedBathroom(boolean hasAttachedBathroom) { this.hasAttachedBathroom = hasAttachedBathroom; }

    public boolean isAc() { return isAc; }
    public void setAc(boolean ac) { isAc = ac; }

    public String getFurniture() { return furniture; }
    public void setFurniture(String furniture) { this.furniture = furniture; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getImages() { return images; }
    public void setImages(List<String> images) { this.images = images; }

    public String getPricingType() { return pricingType; }
    public void setPricingType(String pricingType) { this.pricingType = pricingType; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
