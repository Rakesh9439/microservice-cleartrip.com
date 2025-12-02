package com.property_service.controller;

import com.property_service.dto.APIResponse;
import com.property_service.dto.PropertyDto;
import com.property_service.dto.PropertyResponseDto;
import com.property_service.service.PropertyService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/properties")
public class PropertyController {

    private PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }


    @PostMapping("/addProperty")
    public ResponseEntity<APIResponse<PropertyDto>> addProperty(@RequestBody PropertyDto propertyDto) {

        APIResponse<PropertyDto> response = propertyService.addProperty(propertyDto);

        return ResponseEntity.status(response.getStatus()).body(response);

    }




    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<PropertyResponseDto>> getPropertyById(@PathVariable Long id) {
        APIResponse<PropertyResponseDto> response = propertyService.findPropertyById(id);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

}
