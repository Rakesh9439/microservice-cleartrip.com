package com.booking_service.controller;

import com.booking_service.dto.BookingDto;
import com.booking_service.service.BookingService;
import com.property_service.dto.APIResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/bookings")
public class BookingController {

    private BookingService  bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }


    @PostMapping("/create")
    public APIResponse<?> create(@RequestBody BookingDto bookingDto) {
        return bookingService.createBooking(bookingDto);
    }
}
