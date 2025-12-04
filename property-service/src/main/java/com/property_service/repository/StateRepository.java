package com.property_service.repository;

import com.property_service.entity.State;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StateRepository extends JpaRepository<State, Long> {

    Optional<State> findByNameAndCountry_Name(String name, String countryName);

}