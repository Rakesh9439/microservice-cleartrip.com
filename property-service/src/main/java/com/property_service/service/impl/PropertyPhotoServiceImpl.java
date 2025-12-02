package com.property_service.service.impl;

import com.property_service.dto.APIResponse;
import com.property_service.entity.Property;
import com.property_service.entity.PropertyPhotos;
import com.property_service.repository.PropertyPhotosRepository;
import com.property_service.repository.PropertyRepository;
import com.property_service.service.PropertyPhotoService;
import com.property_service.service.S3Service;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;

@Service
public class PropertyPhotoServiceImpl implements PropertyPhotoService {

       private PropertyPhotosRepository propertyPhotosRepository;

       private PropertyRepository propertyRepository;

       private S3Service s3Service;

    public PropertyPhotoServiceImpl(PropertyPhotosRepository propertyPhotosRepository, PropertyRepository propertyRepository, S3Service s3Service) {
        this.propertyPhotosRepository = propertyPhotosRepository;
        this.propertyRepository = propertyRepository;
        this.s3Service = s3Service;
    }

    @Override
    public APIResponse<?> uploadPhoto(Long propertyId, MultipartFile file, boolean isPrimary) {

        // ---------- Check Property Exists ----------
        Property property = propertyRepository.findById(propertyId)
                .orElse(null);

        if (property == null) {
            APIResponse<Object> response = new APIResponse<>();
            response.setMessage("Property not found");
            response.setStatus(400);
            response.setData(null);
            return response;
        }

        // Convert SINGLE file → ARRAY
        MultipartFile[] filesArray = new MultipartFile[] { file };

        // Upload to S3 (returns array of URLs)
        List<String>uploadedUrls = s3Service.uploadFiles(filesArray);

        // Take first URL
        String uploadedUrl = uploadedUrls.get(0);


        // ---------- Save to Database ----------
        PropertyPhotos photo = new PropertyPhotos();
        photo.setProperty(property);
        photo.setUrl(uploadedUrl);
        photo.setPrimaryPhoto(isPrimary);

        propertyPhotosRepository.save(photo);

        // ---------- Success Response ----------
        APIResponse<PropertyPhotos> response = new APIResponse<>();
        response.setMessage("Photo uploaded successfully");
        response.setStatus(200);
        response.setData(photo);

        return response;


    }

    @Override
    public APIResponse<?> uploadMultiplePhotos(Long propertyId, List<MultipartFile> files) {


        // ---------- Validate Property ----------
        Property property = propertyRepository.findById(propertyId).orElse(null);

        if (property == null) {
            APIResponse<Object> response = new APIResponse<>();
            response.setMessage("Property not found");
            response.setStatus(400);
            response.setData(null);
            return response;
        }

        // ---------- Validate Files ----------
        if (files == null || files.isEmpty()) {
            APIResponse<Object> response = new APIResponse<>();
            response.setMessage("No files provided");
            response.setStatus(400);
            response.setData(null);
            return response;
        }

        // Convert List<MultipartFile> → MultipartFile[]
        MultipartFile[] fileArray = files.toArray(new MultipartFile[0]);

        // ---------- Upload to S3 ----------
        List<String> uploadedUrls = s3Service.uploadFiles(fileArray);

        // ---------- Save All Photos in DB ----------
        List<PropertyPhotos> savedPhotos = new ArrayList<>();

        for (String url : uploadedUrls) {

            PropertyPhotos photo = new PropertyPhotos();
            photo.setProperty(property);
            photo.setUrl(url);
            photo.setPrimaryPhoto(false);  // default

            propertyPhotosRepository.save(photo);
            savedPhotos.add(photo);
        }

        // ---------- Build Response ----------
        APIResponse<List<PropertyPhotos>> response = new APIResponse<>();
        response.setMessage("Photos uploaded successfully");
        response.setStatus(200);
        response.setData(savedPhotos);

        return response;


    }

    @Override
    public APIResponse<?> getPropertyPhotos(Long propertyId) {

        // ---- Check Property Exists ----
        if (!propertyRepository.existsById(propertyId)) {

            APIResponse<Object> response = new APIResponse<>();
            response.setMessage("Property not found");
            response.setStatus(400);
            response.setData(null);

            return response;
        }

        // ---- Fetch Photos ----
        List<PropertyPhotos> photos = propertyPhotosRepository.findByPropertyId(propertyId);


        // ---- If photos list is null or empty ----
        if (photos == null || photos.isEmpty()) {

            APIResponse<Object> response = new APIResponse<>();
            response.setMessage("No photos found for this property");
            response.setStatus(204);
            response.setData(null);
            return response;
        }


        // ---- Prepare Response ----
        APIResponse<List<PropertyPhotos>> response = new APIResponse<>();
        response.setMessage("Photos fetched successfully");
        response.setStatus(200);
        response.setData(photos);

        return response;


    }

    @Override
    public APIResponse<?> deletePhotoById(Long photoId) {

        // ---- Check Photo Exists ----
        PropertyPhotos photo = propertyPhotosRepository.findById(photoId).orElse(null);

        if (photo == null) {

            APIResponse<Object> response = new APIResponse<>();
            response.setMessage("Photo not found");
            response.setStatus(400);
            response.setData(null);

            return response;
        }

        // ---- Delete File From S3 ----
        s3Service.delete(photo.getUrl());

        // ---- Delete From DB ----
        propertyPhotosRepository.delete(photo);

        // ---- Success Response ----
        APIResponse<Object> response = new APIResponse<>();
        response.setMessage("Photo deleted successfully");
        response.setStatus(200);
        response.setData(null);

        return response;


    }
}
