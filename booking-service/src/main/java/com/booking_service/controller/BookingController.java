package com.booking_service.controller;


import com.booking_service.dto.BookingRequestDto;
import com.booking_service.dto.BookingResponseDto;
import com.booking_service.service.BookingService;
import com.property_service.dto.APIResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {

    private BookingService bookingService;


    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    // CREATE BOOKING
    @PostMapping("/create")
    public ResponseEntity<APIResponse<BookingResponseDto>> createBooking(
            @RequestBody BookingRequestDto request) {

        APIResponse<BookingResponseDto> response = bookingService.createBooking(request);

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }
}
