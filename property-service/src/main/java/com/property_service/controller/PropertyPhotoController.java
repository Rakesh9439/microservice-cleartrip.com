package com.property_service.controller;


import com.property_service.dto.APIResponse;
import com.property_service.service.PropertyPhotoService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/photos")
public class PropertyPhotoController {


    private PropertyPhotoService propertyPhotoService;

    public PropertyPhotoController(PropertyPhotoService propertyPhotoService) {
        this.propertyPhotoService = propertyPhotoService;
    }


    @PostMapping("/upload/{propertyId}")
    public APIResponse<?> uploadSinglePhoto(
            @PathVariable Long propertyId,
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "isPrimary", required = false, defaultValue = "false") boolean isPrimary
    ) {
        return propertyPhotoService.uploadPhoto(propertyId, file, isPrimary);
    }

    @PostMapping("/upload-multiple/{propertyId}")
    public APIResponse<?> uploadMultiplePhotos(
            @PathVariable Long propertyId,
            @RequestParam("files") List<MultipartFile> files
    ) {
        return propertyPhotoService.uploadMultiplePhotos(propertyId, files);
    }



    //  GET all photos for a property

    @GetMapping("/{propertyId}")
    public APIResponse<?> getPropertyPhotos(@PathVariable Long propertyId) {
        return propertyPhotoService.getPropertyPhotos(propertyId);
    }


    // Delete Photo
    // ============================================================
    @DeleteMapping("/delete/{photoId}")
    public APIResponse<?> deletePhoto(@PathVariable Long photoId) {
        return propertyPhotoService.deletePhotoById(photoId);
    }


}
