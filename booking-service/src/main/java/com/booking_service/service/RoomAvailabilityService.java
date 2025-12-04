package com.booking_service.service;

import com.booking_service.dto.RoomAvailabilityRequestDto;
import com.booking_service.dto.RoomAvailabilityResponseDto;
import com.property_service.dto.APIResponse;

public interface RoomAvailabilityService {

    APIResponse<RoomAvailabilityResponseDto> addAvailability(RoomAvailabilityRequestDto req);
}
