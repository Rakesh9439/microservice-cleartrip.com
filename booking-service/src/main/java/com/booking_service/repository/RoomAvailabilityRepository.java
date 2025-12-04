package com.booking_service.repository;

import com.booking_service.entity.RoomAvailability;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface RoomAvailabilityRepository extends JpaRepository<RoomAvailability, Long> {

    RoomAvailability findByRoomIdAndAvailableDate(Long roomId, LocalDate availableDate);

    List<RoomAvailability> findByRoomId(Long roomId);
}