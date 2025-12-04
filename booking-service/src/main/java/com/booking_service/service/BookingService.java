package com.booking_service.service;

import com.booking_service.dto.BookingRequestDto;
import com.booking_service.dto.BookingResponseDto;
import com.property_service.dto.APIResponse;

public interface BookingService {

    APIResponse<BookingResponseDto> createBooking(BookingRequestDto request);


}
