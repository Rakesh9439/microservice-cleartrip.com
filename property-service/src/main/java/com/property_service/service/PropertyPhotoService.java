package com.property_service.service;

import com.property_service.dto.APIResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface PropertyPhotoService {

    // Upload a single photo
    APIResponse<?> uploadPhoto(Long propertyId, MultipartFile file, boolean isPrimary);


    // Upload multiple photos
    APIResponse<?> uploadMultiplePhotos(Long propertyId, List<MultipartFile> files);


    // Get all photos of a property
    APIResponse<?> getPropertyPhotos(Long propertyId);

    // Delete specific photo by ID
    APIResponse<?> deletePhotoById(Long photoId);
}
