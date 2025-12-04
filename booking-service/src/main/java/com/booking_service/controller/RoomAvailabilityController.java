package com.booking_service.controller;


import com.booking_service.dto.RoomAvailabilityRequestDto;
import com.booking_service.dto.RoomAvailabilityResponseDto;
import com.booking_service.service.RoomAvailabilityService;
import com.property_service.dto.APIResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/availability")
public class RoomAvailabilityController {

    private RoomAvailabilityService roomAvailabilityService;

    public RoomAvailabilityController(RoomAvailabilityService roomAvailabilityService) {
        this.roomAvailabilityService = roomAvailabilityService;
    }

    // -----------------------------------------------------
    // 1️⃣ ADD AVAILABILITY (POST)
    // -----------------------------------------------------
    @PostMapping("/add")
    public ResponseEntity<APIResponse<RoomAvailabilityResponseDto>> addAvailability(
            @RequestBody RoomAvailabilityRequestDto req) {

        APIResponse<RoomAvailabilityResponseDto> response =
                roomAvailabilityService.addAvailability(req);

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }
}
