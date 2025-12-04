package com.property_service.controller;


import com.property_service.dto.APIResponse;
import com.property_service.dto.RoomsDto;
import com.property_service.service.RoomsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/rooms")
public class RoomsController {



    private RoomsService roomsService;

    public RoomsController(RoomsService roomsService) {
        this.roomsService = roomsService;
    }


    @PostMapping("/{propertyId}/addRoom")
    public ResponseEntity<APIResponse<RoomsDto>> createRoom(
            @PathVariable Long propertyId,
            @RequestBody RoomsDto roomsDto
    ) {

        APIResponse<RoomsDto> response = roomsService.createRoom(propertyId, roomsDto);

        return ResponseEntity
                .status(response.getStatus())
                .body(response);
    }

}
