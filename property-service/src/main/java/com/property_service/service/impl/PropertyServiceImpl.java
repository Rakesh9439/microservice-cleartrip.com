package com.property_service.service.impl;

import com.property_service.dto.*;
import com.property_service.entity.*;
import com.property_service.repository.*;
import com.property_service.service.PropertyService;
import org.springframework.stereotype.Service;
import com.property_service.entity.Rooms;
import com.property_service.dto.PropertyResponseDto;


import java.util.ArrayList;
import java.util.List;


@Service
public class PropertyServiceImpl implements PropertyService {


    private PropertyRepository propertyRepository;
    private StateRepository stateRepository;
    private CountryRepository countryRepository;
    private CityRepository cityRepository;

    private AreaRepository areaRepository;

    private RoomsRepository roomsRepository;

    public PropertyServiceImpl(PropertyRepository propertyRepository, StateRepository stateRepository, CountryRepository countryRepository, CityRepository cityRepository, AreaRepository areaRepository, RoomsRepository roomsRepository) {
        this.propertyRepository = propertyRepository;
        this.stateRepository = stateRepository;
        this.countryRepository = countryRepository;
        this.cityRepository = cityRepository;
        this.areaRepository = areaRepository;
        this.roomsRepository = roomsRepository;
    }

    @Override
    public APIResponse<PropertyDto> addProperty(PropertyDto propertyDto) {


        APIResponse<PropertyDto> response = new APIResponse<>();

        try {

            // 1️⃣ Get Country
            Country country = countryRepository.findByName(propertyDto.getCountryName())
                    .orElse(null);

            if (country == null) {
                response.setStatus(404);
                response.setMessage("Country not found: " + propertyDto.getCountryName());
                return response;
            }

            // 2️⃣ Get State
            State state = stateRepository.findByNameAndCountry_Name(propertyDto.getStateName(), propertyDto.getCountryName())
                    .orElse(null);

            if (state == null) {
                response.setStatus(404);
                response.setMessage("State not found: " + propertyDto.getStateName());
                return response;
            }

            // 3️⃣ Get City
            City city = cityRepository.findByNameAndState_Name(propertyDto.getCityName(), propertyDto.getStateName())
                    .orElse(null);

            if (city == null) {
                response.setStatus(404);
                response.setMessage("City not found: " + propertyDto.getCityName());
                return response;
            }

            // 4️⃣ Get Area
            Area area = areaRepository.findByNameAndCity_Name(propertyDto.getAreaName(), propertyDto.getCityName())
                    .orElse(null);

            if (area == null) {
                response.setStatus(404);
                response.setMessage("Area not found: " + propertyDto.getAreaName());
                return response;
            }

            // 5️⃣ Create Property
            Property property = new Property();
            property.setName(propertyDto.getName());
            property.setPropertyType(propertyDto.getPropertyType());
            property.setDescription(propertyDto.getDescription());
            property.setNumberOfBeds(propertyDto.getNumberOfBeds());
            property.setNumberOfRooms(propertyDto.getNumberOfRooms());
            property.setNumberOfBathrooms(propertyDto.getNumberOfBathrooms());
            property.setNumberOfGuestAllowed(propertyDto.getNumberOfGuestAllowed());

            // 6️⃣ Assign resolved entities
            property.setCountry(country);
            property.setState(state);
            property.setCity(city);
            property.setArea(area);

            // 7️⃣ Save
            Property saved = propertyRepository.save(property);

            // 8️⃣ Prepare Response DTO
            PropertyDto res = new PropertyDto();
            res.setId(saved.getId());
            res.setName(saved.getName());
            res.setPropertyType(saved.getPropertyType());
            res.setDescription(saved.getDescription());
            res.setNumberOfBeds(saved.getNumberOfBeds());
            res.setNumberOfRooms(saved.getNumberOfRooms());
            res.setNumberOfBathrooms(saved.getNumberOfBathrooms());
            res.setNumberOfGuestAllowed(saved.getNumberOfGuestAllowed());

            res.setCountryName(country.getName());
            res.setStateName(state.getName());
            res.setCityName(city.getName());
            res.setAreaName(area.getName());

            // Return response
            response.setStatus(200);
            response.setMessage("Property added successfully!");
            response.setData(res);

            return response;

        } catch (Exception e) {
            response.setStatus(500);
            response.setMessage("Internal Server Error: " + e.getMessage());
            response.setData(null);
            return response;
        }
    }

    @Override
    public APIResponse<PropertyResponseDto> findPropertyById(Long id) {


        APIResponse<PropertyResponseDto> response = new APIResponse<>();

        Property property = propertyRepository.findById(id).orElse(null);

        if (property == null) {
            response.setStatus(404);
            response.setMessage("Property not found with ID: " + id);
            return response;
        }

        // ---- LOCATION DETAILS ----
        LocationResponseDto countryDto = new LocationResponseDto();
        countryDto.setId(property.getCountry().getId());
        countryDto.setName(property.getCountry().getName());

        LocationResponseDto stateDto = new LocationResponseDto();
        stateDto.setId(property.getState().getId());
        stateDto.setName(property.getState().getName());

        LocationResponseDto cityDto = new LocationResponseDto();
        cityDto.setId(property.getCity().getId());
        cityDto.setName(property.getCity().getName());

        LocationResponseDto areaDto = new LocationResponseDto();
        areaDto.setId(property.getArea().getId());
        areaDto.setName(property.getArea().getName());

        // ---- MAIN RESPONSE ----
        PropertyResponseDto dto = new PropertyResponseDto();
        dto.setId(property.getId());
        dto.setName(property.getName());
        dto.setPropertyType(property.getPropertyType());
        dto.setDescription(property.getDescription());
        dto.setNumberOfBeds(property.getNumberOfBeds());
        dto.setNumberOfRooms(property.getNumberOfRooms());
        dto.setNumberOfBathrooms(property.getNumberOfBathrooms());
        dto.setNumberOfGuestAllowed(property.getNumberOfGuestAllowed());
        dto.setCountry(countryDto);
        dto.setState(stateDto);
        dto.setCity(cityDto);
        dto.setArea(areaDto);

        // ------- Photos -------
        List<String> photoUrls = new ArrayList<>();
        String primary = null;

        for (PropertyPhotos photo : property.getPhotos()) {
            photoUrls.add(photo.getUrl());
            if (photo.isPrimaryPhoto()) {
                primary = photo.getUrl();
            }
        }

        dto.setPhotos(photoUrls);
        dto.setPrimaryPhoto(primary);


        // 4️⃣ Fetch rooms for this property
        List<Rooms> rooms = roomsRepository.findByPropertyId(property.getId());

        // 4️⃣ ✔ Fetch Rooms for this property
        List<RoomResponseDto> roomDtos = rooms.stream().map(room -> {
            RoomResponseDto r = new RoomResponseDto();
            r.setId(room.getId());
            r.setRoomType(room.getRoomType());
            r.setBasePrice(room.getBasePrice());
            return r;
        }).toList();

        dto.setRooms(roomDtos);


        response.setStatus(200);
        response.setMessage("Property fetched successfully!");
        response.setData(dto);
        return response;


    }








}
