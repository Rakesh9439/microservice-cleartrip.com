package com.booking_service.repository;

import com.booking_service.entity.BookingDate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingDateRepository extends JpaRepository<BookingDate, Long> {
}