package com.booking_service.dto;

import com.property_service.dto.PropertyResponseDto;
import com.property_service.dto.RoomResponseDto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class BookingResponseDto {

    private Long bookingId;

    private Long propertyId;
    private Long roomId;

    private PropertyResponseDto property;  // 🔥 ADD
    private RoomResponseDto room;          // 🔥 ADD

    private String name;
    private String email;
    private String mobile;

    private LocalDate checkInDate;
    private LocalDate checkOutDate;

    private int roomsBooked;

    private double perNightPrice;
    private int totalNights;
    private double totalPrice;

    private LocalDateTime bookingDate;

    private String paymentId;
    private String status;

    // Getters & Setters...


    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }

    public Long getRoomId() {
        return roomId;
    }

    public void setRoomId(Long roomId) {
        this.roomId = roomId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
    }

    public int getRoomsBooked() {
        return roomsBooked;
    }

    public void setRoomsBooked(int roomsBooked) {
        this.roomsBooked = roomsBooked;
    }

    public double getPerNightPrice() {
        return perNightPrice;
    }

    public void setPerNightPrice(double perNightPrice) {
        this.perNightPrice = perNightPrice;
    }

    public int getTotalNights() {
        return totalNights;
    }

    public void setTotalNights(int totalNights) {
        this.totalNights = totalNights;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public PropertyResponseDto getProperty() {
        return property;
    }

    public void setProperty(PropertyResponseDto property) {
        this.property = property;
    }

    public RoomResponseDto getRoom() {
        return room;
    }

    public void setRoom(RoomResponseDto room) {
        this.room = room;
    }
}
