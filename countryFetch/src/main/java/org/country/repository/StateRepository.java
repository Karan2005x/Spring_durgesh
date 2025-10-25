package org.country.repository;

import org.country.entities.State;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StateRepository extends JpaRepository<State, Long> {

    // Find all states for a given country ID
    List<State> findByCountryCountryId(Long countryId);

}