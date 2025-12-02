package com.booking_service.service.impl;

import com.booking_service.clients.PropertyClient;
import com.booking_service.dto.BookingDto;
import com.booking_service.dto.BookingResponse;
import com.booking_service.entity.BookingDate;
import com.booking_service.entity.Bookings;
import com.booking_service.repository.BookingDateRepository;
import com.booking_service.repository.BookingsRepository;
import com.booking_service.service.BookingService;
import com.property_service.dto.APIResponse;
import com.property_service.dto.PropertyDto;
import com.property_service.dto.PropertyResponseDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;


@Service
public class BookingServiceImpl implements BookingService {

    private BookingsRepository bookingsRepository;
    private BookingDateRepository bookingDateRepository;

    private PropertyClient propertyClient;

    public BookingServiceImpl(BookingsRepository bookingsRepository, BookingDateRepository bookingDateRepository, PropertyClient propertyClient) {
        this.bookingsRepository = bookingsRepository;
        this.bookingDateRepository = bookingDateRepository;
        this.propertyClient = propertyClient;
    }

    @Override
    public APIResponse<?> createBooking(BookingDto bookingDto) {

        // 1. Fetch property details
        var res = propertyClient.getPropertyById(bookingDto.getPropertyId());
        if (res == null || res.getData() == null) {

            APIResponse<Object> response = new APIResponse<>();
            response.setMessage("Property not found");
            response.setStatus(400);
            response.setData(null);
            return response;
        }

        PropertyResponseDto propertyResponseDto = res.getData();

        // ========= 2. Validate Dates =========
        if (bookingDto.getCheckInDate() == null || bookingDto.getCheckOutDate() == null) {

            APIResponse<Object> response = new APIResponse<>();
            response.setMessage("Check-in and Check-out dates are required !");
            response.setStatus(400);
            response.setData(null);
            return response;
        }

        long nights = ChronoUnit.DAYS.between(
                bookingDto.getCheckInDate(),
                bookingDto.getCheckOutDate()
        );

        if (nights <= 0) {
            APIResponse<Object> response = new APIResponse<>();
            response.setMessage("Invalid dates! Check-out must be after Check-in.");
            response.setStatus(400);
            response.setData(null);
            return response;
        }

        // ========= 3. Calculate Price =========
        double perNight = bookingDto.getPerNightPrice();
        double totalPrice = perNight * nights;

        // ========= 4. Create Booking =========
        Bookings booking = new Bookings();
        booking.setPropertyId(bookingDto.getPropertyId());
        booking.setRoomId(bookingDto.getRoomId());

        booking.setName(bookingDto.getName());
        booking.setEmail(bookingDto.getEmail());
        booking.setMobile(bookingDto.getMobile());

        booking.setCheckInDate(bookingDto.getCheckInDate());
        booking.setCheckOutDate(bookingDto.getCheckOutDate());

        booking.setPerNightPrice(perNight);
        booking.setTotalNights((int) nights);
        booking.setTotalPrice(totalPrice);
        booking.setStatus("PENDING_PAYMENT");

        Bookings savedBooking = bookingsRepository.save(booking);

        // ========= 5. Save All Dates =========
        List<BookingDate> list = new ArrayList<>();

        if (bookingDto.getDates() != null) {
            for (LocalDate d : bookingDto.getDates()) {
                BookingDate bd = new BookingDate();
                bd.setBooking(savedBooking);
                bd.setDate(d);
                list.add(bd);
            }
            bookingDateRepository.saveAll(list);
        }

        // ========= 6. Final Combined Response =========
        BookingResponse fullResponse = new BookingResponse(savedBooking, propertyResponseDto);

        APIResponse<BookingResponse> response = new APIResponse<>();
        response.setMessage("Booking created Successfully!");
        response.setStatus(200);
        response.setData(fullResponse);   // ✔ FIX: send full response

        return response;
    }
}
