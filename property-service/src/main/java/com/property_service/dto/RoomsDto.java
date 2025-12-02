package com.property_service.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.property_service.entity.Property;
import jakarta.persistence.*;


public class RoomsDto {

    private long id;

    private String roomType;

    private double basePrice;

    // OPTIONAL fields (use if needed)
    // private Integer maxGuests;
    // private Integer beds;

    private Property property;


    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        this.basePrice = basePrice;
    }

    public Property getProperty() {
        return property;
    }

    public void setProperty(Property property) {
        this.property = property;
    }
}
