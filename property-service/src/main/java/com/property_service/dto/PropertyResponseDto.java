package com.property_service.dto;

import java.util.List;

public class PropertyResponseDto {


    private Long id;

    private String name;
    private String propertyType;
    private String description;

    private int numberOfBeds;
    private int numberOfRooms;
    private int numberOfBathrooms;
    private int numberOfGuestAllowed;

    private LocationResponseDto country;
    private LocationResponseDto state;
    private LocationResponseDto city;
    private LocationResponseDto area;

    private List<String> photos;     // only URLs
    private String primaryPhoto;     // main display image


    private List<RoomResponseDto> rooms;



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPropertyType() {
        return propertyType;
    }

    public void setPropertyType(String propertyType) {
        this.propertyType = propertyType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }

    public int getNumberOfRooms() {
        return numberOfRooms;
    }

    public void setNumberOfRooms(int numberOfRooms) {
        this.numberOfRooms = numberOfRooms;
    }

    public int getNumberOfBathrooms() {
        return numberOfBathrooms;
    }

    public void setNumberOfBathrooms(int numberOfBathrooms) {
        this.numberOfBathrooms = numberOfBathrooms;
    }

    public int getNumberOfGuestAllowed() {
        return numberOfGuestAllowed;
    }

    public void setNumberOfGuestAllowed(int numberOfGuestAllowed) {
        this.numberOfGuestAllowed = numberOfGuestAllowed;
    }

    public LocationResponseDto getCountry() {
        return country;
    }

    public void setCountry(LocationResponseDto country) {
        this.country = country;
    }

    public LocationResponseDto getState() {
        return state;
    }

    public void setState(LocationResponseDto state) {
        this.state = state;
    }

    public LocationResponseDto getCity() {
        return city;
    }

    public void setCity(LocationResponseDto city) {
        this.city = city;
    }

    public LocationResponseDto getArea() {
        return area;
    }

    public void setArea(LocationResponseDto area) {
        this.area = area;
    }


    public List<String> getPhotos() {
        return photos;
    }

    public void setPhotos(List<String> photos) {
        this.photos = photos;
    }

    public String getPrimaryPhoto() {
        return primaryPhoto;
    }

    public void setPrimaryPhoto(String primaryPhoto) {
        this.primaryPhoto = primaryPhoto;
    }


    public List<RoomResponseDto> getRooms() {
        return rooms;
    }

    public void setRooms(List<RoomResponseDto> rooms) {
        this.rooms = rooms;
    }
}
