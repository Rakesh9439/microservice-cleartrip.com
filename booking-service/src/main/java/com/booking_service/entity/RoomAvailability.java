package com.booking_service.entity;


import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(
        name = "room_availability",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"room_id", "available_date"})
        }
)
public class RoomAvailability {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "room_id", nullable = false)
    private Long roomId;   // comes from PROPERTY SERVICE

    @Column(name = "available_date", nullable = false)
    private LocalDate availableDate;

    @Column(name = "available_count", nullable = false)
    private int availableCount;

    @Column(name = "price", nullable = false)
    private double price;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public LocalDate getAvailableDate() {
        return availableDate;
    }

    public void setAvailableDate(LocalDate availableDate) {
        this.availableDate = availableDate;
    }

    public int getAvailableCount() {
        return availableCount;
    }

    public void setAvailableCount(int availableCount) {
        this.availableCount = availableCount;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
