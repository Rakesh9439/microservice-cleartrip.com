package com.property_service.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.property_service.entity.Property;
import jakarta.persistence.*;


public class RoomsDto {

    private Long id;
    private String roomType;
    private double basePrice;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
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
}
