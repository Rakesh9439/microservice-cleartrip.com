package com.booking_service.service.impl;

import com.booking_service.clients.PropertyClient;
import com.booking_service.constants.BookingStatus;
import com.booking_service.dto.BookingRequestDto;
import com.booking_service.dto.BookingResponseDto;
import com.booking_service.entity.BookingDate;
import com.booking_service.entity.Bookings;
import com.booking_service.entity.RoomAvailability;
import com.booking_service.repository.BookingDateRepository;
import com.booking_service.repository.BookingsRepository;
import com.booking_service.repository.RoomAvailabilityRepository;
import com.booking_service.service.BookingService;
import com.property_service.dto.APIResponse;
import com.property_service.dto.PropertyResponseDto;
import com.property_service.dto.RoomResponseDto;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class BookingServiceImpl implements BookingService {

    private BookingsRepository bookingsRepository;
    private BookingDateRepository bookingDateRepository;
    private RoomAvailabilityRepository roomAvailabilityRepository;
    private PropertyClient propertyClient;

    public BookingServiceImpl(
            BookingsRepository bookingsRepository,
            BookingDateRepository bookingDateRepository,
            RoomAvailabilityRepository roomAvailabilityRepository,
            PropertyClient propertyClient) {
        this.bookingsRepository = bookingsRepository;
        this.bookingDateRepository = bookingDateRepository;
        this.roomAvailabilityRepository = roomAvailabilityRepository;
        this.propertyClient = propertyClient;
    }

    @Override
    public APIResponse<BookingResponseDto> createBooking(BookingRequestDto request) {
        // Response wrapper
        APIResponse<BookingResponseDto> response = new APIResponse<>();

        // 1️⃣ Fetch property details from PROPERTY-SERVICE
        APIResponse<PropertyResponseDto> pResponse =
                propertyClient.getPropertyById(request.getPropertyId());

        if (pResponse == null || pResponse.getData() == null) {
            response.setMessage("Property not found with ID: " + request.getPropertyId());
            response.setStatus(404);
            return response;
        }

        PropertyResponseDto property = pResponse.getData();

        // 2️⃣ Verify room belongs to the property
        RoomResponseDto selectedRoom = property.getRooms()
                .stream()
                .filter(r -> r.getId() == request.getRoomId())
                .findFirst()
                .orElse(null);

        if (selectedRoom == null) {
            response.setMessage("Room " + request.getRoomId() +
                    " does not belong to Property " + request.getPropertyId());
            response.setStatus(400);
            return response;
        }

        LocalDate checkIn = request.getCheckInDate();
        LocalDate checkOut = request.getCheckOutDate();
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);

        if (nights <= 0) {
            response.setMessage("Invalid check-in/check-out dates!");
            response.setStatus(400);
            return response;
        }

        double perNightPrice = 0;

        // 3️⃣ Check availability for all dates
        for (LocalDate date = checkIn; date.isBefore(checkOut); date = date.plusDays(1)) {

            RoomAvailability av =
                    roomAvailabilityRepository.findByRoomIdAndAvailableDate(request.getRoomId(), date);

            if (av == null || av.getAvailableCount() <= 0) {
                response.setMessage("Room not available on: " + date);
                response.setStatus(400);
                return response;
            }

            perNightPrice = av.getPrice();
        }

        double totalPrice = perNightPrice * nights;

        // 4️⃣ Save main booking details
        Bookings booking = new Bookings();
        booking.setPropertyId(request.getPropertyId());
        booking.setRoomId(request.getRoomId());
        booking.setName(request.getName());
        booking.setEmail(request.getEmail());
        booking.setMobile(request.getMobile());
        booking.setCheckInDate(checkIn);
        booking.setCheckOutDate(checkOut);
        booking.setPerNightPrice(perNightPrice);
        booking.setTotalNights((int) nights);
        booking.setTotalPrice(totalPrice);
        booking.setStatus(BookingStatus.CONFIRMED);

        Bookings savedBooking = bookingsRepository.save(booking);

        // 5️⃣ Save each booked date + reduce availability
        for (LocalDate date = checkIn; date.isBefore(checkOut); date = date.plusDays(1)) {

            BookingDate bd = new BookingDate();
            bd.setBooking(savedBooking);
            bd.setDate(date);
            bookingDateRepository.save(bd);

            RoomAvailability av =
                    roomAvailabilityRepository.findByRoomIdAndAvailableDate(request.getRoomId(), date);

            av.setAvailableCount(av.getAvailableCount() - 1);
            roomAvailabilityRepository.save(av);
        }

        // 6️⃣ Build Booking Response DTO (with property + room details)
        BookingResponseDto dto = new BookingResponseDto();
        dto.setBookingId(savedBooking.getId());
        dto.setPropertyId(savedBooking.getPropertyId());
        dto.setRoomId(savedBooking.getRoomId());

        dto.setProperty(property);      // full property details
        dto.setRoom(selectedRoom);      // full selected room details

        dto.setName(savedBooking.getName());
        dto.setEmail(savedBooking.getEmail());
        dto.setMobile(savedBooking.getMobile());
        dto.setCheckInDate(savedBooking.getCheckInDate());
        dto.setCheckOutDate(savedBooking.getCheckOutDate());
        dto.setPerNightPrice(perNightPrice);
        dto.setTotalNights(savedBooking.getTotalNights());
        dto.setTotalPrice(totalPrice);
        dto.setStatus(savedBooking.getStatus().name());

        // 7️⃣ Return final response
        response.setMessage("Booking confirmed successfully!");
        response.setStatus(201);
        response.setData(dto);

        return response;
    }

}
