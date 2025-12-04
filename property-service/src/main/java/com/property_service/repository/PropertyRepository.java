package com.property_service.repository;

import com.property_service.entity.Property;
import com.property_service.entity.Rooms;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface PropertyRepository extends JpaRepository<Property, Long> {


         // Check duplicate property inside same area
    boolean existsByNameAndArea_Id(String name, Long areaId);


    Optional<Property> findByName(String name);



    @Query("SELECT p FROM Property p " +
            "WHERE (:area IS NULL OR LOWER(p.area.name) = LOWER(:area)) " +
            "AND (:city IS NULL OR LOWER(p.city.name) = LOWER(:city)) " +
            "AND (:state IS NULL OR LOWER(p.state.name) = LOWER(:state)) " +
            "AND (:country IS NULL OR LOWER(p.country.name) = LOWER(:country))")
    List<Property> searchProperties(String area, String city, String state, String country);




}