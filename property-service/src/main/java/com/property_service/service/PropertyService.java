package com.property_service.service;

import com.property_service.dto.APIResponse;
import com.property_service.dto.PropertyDto;
import com.property_service.dto.PropertyResponseDto;

import java.util.List;

public interface PropertyService {


    // ADD NEW PROPERTY
    APIResponse<PropertyDto> addProperty(PropertyDto propertyDto);


    APIResponse<PropertyResponseDto> findPropertyById(Long id);




}
