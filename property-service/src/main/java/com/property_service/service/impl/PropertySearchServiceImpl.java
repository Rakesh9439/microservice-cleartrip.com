package com.property_service.service.impl;

import com.property_service.dto.APIResponse;
import com.property_service.dto.PropertySearchDto;
import com.property_service.entity.Property;
import com.property_service.repository.PropertyRepository;
import com.property_service.service.PropertySearchService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertySearchServiceImpl implements PropertySearchService {

    private PropertyRepository propertyRepository;

    public PropertySearchServiceImpl(PropertyRepository propertyRepository) {
        this.propertyRepository = propertyRepository;
    }

    @Override
    public APIResponse<List<Property>> searchProperties(PropertySearchDto searchDto) {


        List<Property> properties = propertyRepository.searchProperties(
                searchDto.getArea(),
                searchDto.getCity(),
                searchDto.getState(),
                searchDto.getCountry()
        );


        // Create response object
        APIResponse<List<Property>> response = new APIResponse<>();

        response.setStatus(200);  // int
        response.setMessage("Properties fetched successfully!"); // String
        response.setData(properties);  // List<Property>

        return response;


    }



}
