package com.booking_service.dto;

import com.booking_service.entity.Bookings;
import com.property_service.dto.PropertyDto;
import com.property_service.dto.PropertyResponseDto;

public class BookingResponse {

    private Bookings booking;

    private PropertyResponseDto propertyResponseDto;


    public BookingResponse(Bookings booking, PropertyResponseDto propertyResponseDto) {
        this.booking = booking;
        this.propertyResponseDto = propertyResponseDto;
    }

    public Bookings getBooking() {
        return booking;
    }

    public void setBooking(Bookings booking) {
        this.booking = booking;
    }

    public PropertyResponseDto getPropertyResponseDto() {
        return propertyResponseDto;
    }

    public void setPropertyResponseDto(PropertyResponseDto propertyResponseDto) {
        this.propertyResponseDto = propertyResponseDto;
    }
}
