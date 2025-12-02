package com.property_service.repository;

import com.property_service.entity.Property;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PropertyRepository extends JpaRepository<Property, Long> {


         // Check duplicate property inside same area
    boolean existsByNameAndArea_Id(String name, Long areaId);
}