package com.property_service.service.impl;

import com.property_service.dto.APIResponse;
import com.property_service.dto.LocationResponseDto;
import com.property_service.dto.PropertyDto;
import com.property_service.dto.PropertyResponseDto;
import com.property_service.entity.*;
import com.property_service.repository.*;
import com.property_service.service.PropertyService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class PropertyServiceImpl implements PropertyService {


    private PropertyRepository propertyRepository;
    private StateRepository stateRepository;
    private CountryRepository countryRepository;
    private CityRepository cityRepository;

    private AreaRepository areaRepository;

    public PropertyServiceImpl(PropertyRepository propertyRepository, StateRepository stateRepository, CountryRepository countryRepository, CityRepository cityRepository, AreaRepository areaRepository) {
        this.propertyRepository = propertyRepository;
        this.stateRepository = stateRepository;
        this.countryRepository = countryRepository;
        this.cityRepository = cityRepository;
        this.areaRepository = areaRepository;
    }

    @Override
    public APIResponse<PropertyDto> addProperty(PropertyDto propertyDto) {


        APIResponse<PropertyDto> response = new APIResponse<>();


        try {
            // --------- Check if property already exists ---------
            boolean exists = propertyRepository.existsByNameAndArea_Id(
                    propertyDto.getName(), propertyDto.getAreaId());

            if (exists) {
                response.setStatus(400);
                response.setMessage("Property with same name already exists in this area!");
                response.setData(null);
                return response;
            }

            // --------- Validate Location ---------
            Country country = countryRepository.findById(propertyDto.getCountryId()).orElse(null);
            if (country == null) {
                response.setStatus(404);
                response.setMessage("Country not found with ID: " + propertyDto.getCountryId());
                response.setData(null);
                return response;
            }

            State state = stateRepository.findById(propertyDto.getStateId()).orElse(null);
            if (state == null) {
                response.setStatus(404);
                response.setMessage("State not found with ID: " + propertyDto.getStateId());
                response.setData(null);
                return response;
            }

            City city = cityRepository.findById(propertyDto.getCityId()).orElse(null);
            if (city == null) {
                response.setStatus(404);
                response.setMessage("City not found with ID: " + propertyDto.getCityId());
                response.setData(null);
                return response;
            }

            Area area = areaRepository.findById(propertyDto.getAreaId()).orElse(null);
            if (area == null) {
                response.setStatus(404);
                response.setMessage("Area not found with ID: " + propertyDto.getAreaId());
                response.setData(null);
                return response;
            }

            // --------- Create Property Object ---------
            Property property = new Property();
            property.setName(propertyDto.getName());
            property.setPropertyType(propertyDto.getPropertyType());
            property.setDescription(propertyDto.getDescription());
            property.setNumberOfBeds(propertyDto.getNumberOfBeds());
            property.setNumberOfRooms(propertyDto.getNumberOfRooms());
            property.setNumberOfBathrooms(propertyDto.getNumberOfBathrooms());
            property.setNumberOfGuestAllowed(propertyDto.getNumberOfGuestAllowed());

            property.setCountry(country);
            property.setState(state);
            property.setCity(city);
            property.setArea(area);

            Property saved = propertyRepository.save(property);

            // --------- Build Response DTO ---------
            PropertyDto responseDto = new PropertyDto();
            responseDto.setId(saved.getId());
            responseDto.setName(saved.getName());
            responseDto.setPropertyType(saved.getPropertyType());
            responseDto.setDescription(saved.getDescription());
            responseDto.setNumberOfBeds(saved.getNumberOfBeds());
            responseDto.setNumberOfRooms(saved.getNumberOfRooms());
            responseDto.setNumberOfBathrooms(saved.getNumberOfBathrooms());
            responseDto.setNumberOfGuestAllowed(saved.getNumberOfGuestAllowed());
            responseDto.setCountryId(country.getId());
            responseDto.setStateId(state.getId());
            responseDto.setCityId(city.getId());
            responseDto.setAreaId(area.getId());

            // --------- Return Success APIResponse ---------
            response.setStatus(200);
            response.setMessage("Property created successfully!");
            response.setData(responseDto);
            return response;

        } catch (Exception ex) {

            APIResponse<PropertyDto> errorResponse = new APIResponse<>();
            errorResponse.setStatus(500);
            errorResponse.setMessage("Internal Server Error: " + ex.getMessage());
            errorResponse.setData(null);
            return errorResponse;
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


        response.setStatus(200);
        response.setMessage("Property fetched successfully!");
        response.setData(dto);
        return response;


    }
}
