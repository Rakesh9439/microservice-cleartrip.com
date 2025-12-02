package com.property_service.repository;

import com.property_service.entity.PropertyPhotos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PropertyPhotosRepository extends JpaRepository<PropertyPhotos, Long> {


    List<PropertyPhotos> findByPropertyId(Long propertyId);
}