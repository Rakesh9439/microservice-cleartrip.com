package com.property_service.service;

import com.property_service.dto.APIResponse;
import com.property_service.dto.RoomsDto;

public interface RoomsService {


    APIResponse<RoomsDto> createRoom(Long propertyId, RoomsDto roomsDto);
}
