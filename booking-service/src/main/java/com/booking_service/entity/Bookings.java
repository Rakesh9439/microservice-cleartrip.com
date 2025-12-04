package com.booking_service.entity;

import com.booking_service.constants.BookingStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;


@Entity
@Table(name = "bookings")
public class Bookings {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ------ PROPERTY & ROOM (from PROPERTY SERVICE) ------
    @Column(nullable = false)
    private Long propertyId;

    @Column(nullable = false)
    private Long roomId;

    // ------ GUEST DETAILS ------
    @Column(name = "name",nullable = false)
    private String name;

    @Column(name = "email",nullable = false)
    private String email;

    @Column(name = "mobile",nullable = false)
    private String mobile;

    // ------ BOOKING DATES ------
    @Column(name = "check_in_date",nullable = false)
    private LocalDate checkInDate;

    @Column(name = "check_out_date",nullable = false)
    private LocalDate checkOutDate;

    // No. of rooms booked
    @Column(nullable = false)
    private int roomsBooked;

    // ------ PRICING ------

    // Price for 1 night (dynamic price from RoomAvailability)
    @Column(name = "per_night_price",nullable = false)
    private double perNightPrice;

    // Total nights = checkOut - checkIn
    @Column(name = "total_night",nullable = false)
    private int totalNights;

    // Total amount = perNightPrice * totalNights * roomsBooked
    @Column(name = "total_price",nullable = false)
    private double totalPrice;

    // ------ BOOKING META ------
    @Column(name = "booking_date",nullable = false)
    private LocalDateTime bookingDate = LocalDateTime.now();


    @Column(name = "payment_id")
    private String paymentId;   // Payment Gateway ID

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BookingStatus status;



    // ------ RELATION WITH BOOKING_DATES TABLE ------
    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<BookingDate> bookedDates;

    // ------ GETTERS & SETTERS ------


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public List<BookingDate> getBookedDates() {
        return bookedDates;
    }

    public void setBookedDates(List<BookingDate> bookedDates) {
        this.bookedDates = bookedDates;
    }
}
