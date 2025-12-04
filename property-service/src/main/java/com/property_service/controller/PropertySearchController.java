package com.property_service.controller;


import com.property_service.dto.APIResponse;
import com.property_service.dto.PropertySearchDto;
import com.property_service.entity.Property;
import com.property_service.service.PropertySearchService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/properties")
public class PropertySearchController {

    private PropertySearchService propertySearchService;

    public PropertySearchController(PropertySearchService propertySearchService) {
        this.propertySearchService = propertySearchService;
    }



    @GetMapping("/search")
    public ResponseEntity<APIResponse<List<Property>>> searchProperties(
            @RequestParam(required = false) String area,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String state,
            @RequestParam(required = false) String country
    ) {

        PropertySearchDto dto = new PropertySearchDto();
        dto.setArea(area);
        dto.setCity(city);
        dto.setState(state);
        dto.setCountry(country);

        return ResponseEntity.ok(propertySearchService.searchProperties(dto));
    }
}
