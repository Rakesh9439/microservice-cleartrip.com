package com.booking_service.service;

import com.booking_service.dto.BookingDto;
import com.property_service.dto.APIResponse;

public interface BookingService {

    APIResponse<?> createBooking(BookingDto bookingDto);
}
