package com.property_service.service;

import com.property_service.dto.APIResponse;
import com.property_service.dto.PropertySearchDto;
import com.property_service.entity.Property;

import java.util.List;

public interface PropertySearchService {

    APIResponse<List<Property>> searchProperties(PropertySearchDto searchDto);
}
