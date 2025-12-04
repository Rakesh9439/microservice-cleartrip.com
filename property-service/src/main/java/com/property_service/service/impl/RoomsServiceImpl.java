package com.property_service.service.impl;

import com.property_service.dto.APIResponse;
import com.property_service.dto.RoomsDto;
import com.property_service.entity.Property;
import com.property_service.entity.Rooms;
import com.property_service.repository.PropertyRepository;
import com.property_service.repository.RoomsRepository;
import com.property_service.service.RoomsService;
import org.springframework.stereotype.Service;


@Service
public class RoomsServiceImpl implements RoomsService {


    private RoomsRepository roomsRepository;
    private PropertyRepository propertyRepository;

    public RoomsServiceImpl(RoomsRepository roomsRepository, PropertyRepository propertyRepository) {
        this.roomsRepository = roomsRepository;
        this.propertyRepository = propertyRepository;
    }


    @Override
    public APIResponse<RoomsDto> createRoom(Long propertyId, RoomsDto roomsDto) {



        APIResponse<RoomsDto> response = new APIResponse<>();

        // 1️⃣ Validate Property
        Property property = propertyRepository.findById(propertyId).orElse(null);

        if (property == null) {
            response.setStatus(404);
            response.setMessage("Property not found with ID: " + propertyId);
            response.setData(null);
            return response;
        }

        // 2️⃣ Check duplicate roomType
        boolean exists = roomsRepository.existsByRoomTypeAndPropertyId(
                roomsDto.getRoomType(),
                propertyId
        );

        if (exists) {
            response.setStatus(400);
            response.setMessage(
                    "Room type '" + roomsDto.getRoomType() +
                            "' already exists in property '" + property.getName() +
                            "' (ID: " + propertyId + ")"
            );
            response.setData(null);
            return response;
        }

        // 3️⃣ DTO → Entity
        Rooms room = new Rooms();
        room.setRoomType(roomsDto.getRoomType());
        room.setBasePrice(roomsDto.getBasePrice());
        room.setProperty(property);

        // 4️⃣ Save Entity
        Rooms savedRoom = roomsRepository.save(room);

        // 5️⃣ Entity → DTO
        RoomsDto dto = new RoomsDto();
        dto.setId(savedRoom.getId());
        dto.setRoomType(savedRoom.getRoomType());
        dto.setBasePrice(savedRoom.getBasePrice());

        // 6️⃣ Success Response
        response.setStatus(201);
        response.setMessage("Room added successfully to property '"
                + property.getName() + "' (ID: " + propertyId + ")");
        response.setData(dto);

        return response;
    }
}
