package com.property_service.repository;

import com.property_service.entity.Area;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AreaRepository extends JpaRepository<Area, Long> {


    Optional<Area> findByNameAndCity_Name(String name, String cityName);

}