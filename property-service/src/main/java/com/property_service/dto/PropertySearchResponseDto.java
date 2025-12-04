package com.property_service.dto;

import java.util.List;

public class PropertySearchResponseDto {

    private Long id;
    private String name;
    private String propertyType;
    private String description;

    private int numberOfBeds;
    private int numberOfRooms;
    private int numberOfBathrooms;
    private int numberOfGuestAllowed;

    private String country;
    private String state;
    private String city;
    private String area;

    private List<PropertyPhotosDto> photos;
    private List<RoomsDto> rooms;
}
