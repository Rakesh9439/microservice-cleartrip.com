package com.property_service.dto;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.property_service.entity.Property;
import jakarta.persistence.*;




public class PropertyPhotosDto {

    private Long id;
    private String url;
    private boolean primaryPhoto;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public boolean isPrimaryPhoto() {
        return primaryPhoto;
    }

    public void setPrimaryPhoto(boolean primaryPhoto) {
        this.primaryPhoto = primaryPhoto;
    }
}


