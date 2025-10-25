package org.country.controller;

import org.country.dto.CityBO;
import org.country.entities.City;
import org.country.servies.LocationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class LocationController {
    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }


    @GetMapping("/locations-map")
    public Map<String, Map<String, List<CityBO>>> getLocationsMap() {
        return locationService.getCountryStateCityMap();
    }
}
