package com.payment_service.clients;

import com.payment_service.dto.APIResponse;
import com.payment_service.dto.BookingDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;

public interface BookingClient {

    @PutMapping("/api/v1/bookings/update-status/{bookingId}/{status}")
    APIResponse<?> updateBookingStatus(@PathVariable Long bookingId, @PathVariable String status);

    @GetMapping("/api/v1/bookings/{id}")
    APIResponse<BookingDto> getBookingById(@PathVariable Long id);
}
