package com.property_service.repository;

import com.property_service.entity.Rooms;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoomsRepository extends JpaRepository<Rooms, Long> {


    boolean existsByRoomTypeAndPropertyId(String roomType, long propertyId);

    List<Rooms> findByPropertyId(long propertyId);
}