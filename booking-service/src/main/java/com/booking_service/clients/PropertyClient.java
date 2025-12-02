package com.booking_service.clients;

import com.property_service.dto.APIResponse;

import com.property_service.dto.PropertyResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@FeignClient(name = "PROPERTY-SERVICE")
public interface PropertyClient {

    @GetMapping("/api/v1/properties/{id}")
    APIResponse<PropertyResponseDto> getPropertyById(@PathVariable Long id);
}
