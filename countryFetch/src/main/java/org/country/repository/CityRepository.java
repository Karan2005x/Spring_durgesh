package org.country.repository;

import org.country.entities.City;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CityRepository extends JpaRepository<City, Long> {

    // Find all cities for a given state ID
    List<City> findByStateStateId(Long stateId);

}