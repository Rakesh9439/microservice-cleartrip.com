package com.booking_service.service.impl;

import com.booking_service.dto.RoomAvailabilityRequestDto;
import com.booking_service.dto.RoomAvailabilityResponseDto;
import com.booking_service.entity.RoomAvailability;
import com.booking_service.service.RoomAvailabilityService;
import com.property_service.dto.APIResponse;
import com.booking_service.repository.RoomAvailabilityRepository;


import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class RoomAvailabilityServiceImpl implements RoomAvailabilityService {

   private RoomAvailabilityRepository roomAvailabilityRepository;

    public RoomAvailabilityServiceImpl(RoomAvailabilityRepository roomAvailabilityRepository) {
        this.roomAvailabilityRepository = roomAvailabilityRepository;
    }


    @Override
    public APIResponse<RoomAvailabilityResponseDto> addAvailability(RoomAvailabilityRequestDto req) {

        APIResponse<RoomAvailabilityResponseDto> response = new APIResponse<>();

        // 🔍 Check duplicate: roomId + date pair
        RoomAvailability existing =
                roomAvailabilityRepository.findByRoomIdAndAvailableDate(
                        req.getRoomId(),
                        req.getAvailableDate()
                );

        if (existing != null) {
            response.setStatus(400);
            response.setMessage(
                    "Availability already exists for roomId " + req.getRoomId() +
                            " on date " + req.getAvailableDate()
            );
            return response;
        }

        // ➕ Create new availability
        RoomAvailability av = new RoomAvailability();
        av.setRoomId(req.getRoomId());
        av.setAvailableDate(req.getAvailableDate());
        av.setAvailableCount(req.getAvailableCount());
        av.setPrice(req.getPrice());

        RoomAvailability saved = roomAvailabilityRepository.save(av);

        response.setStatus(201);
        response.setMessage("Availability added successfully!");
        response.setData(toDto(saved));

        return response;
    }


    private RoomAvailabilityResponseDto toDto(RoomAvailability av) {
        RoomAvailabilityResponseDto dto = new RoomAvailabilityResponseDto();

        dto.setId(av.getId());
        dto.setRoomId(av.getRoomId());
        dto.setAvailableDate(av.getAvailableDate());
        dto.setAvailableCount(av.getAvailableCount());
        dto.setPrice(av.getPrice());

        return dto;
    }


}
