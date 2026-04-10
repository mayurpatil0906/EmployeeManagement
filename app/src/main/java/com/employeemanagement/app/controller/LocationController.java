package com.employeemanagement.app.controller;

import com.employeemanagement.app.dto.LocationRequestDto;
import com.employeemanagement.app.dto.LocationResponseDto;
import com.employeemanagement.app.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/locations")
public class LocationController {

    private final LocationService locationService;

    public LocationController(LocationService locationService) {
        this.locationService = locationService;
    }

    @PostMapping
    public LocationResponseDto createLocation(@Valid @RequestBody LocationRequestDto dto) {
        return locationService.createLocation(dto);
    }

    @GetMapping
    public List<LocationResponseDto> getAllLocations() {
        return locationService.getAllLocations();
    }

    @GetMapping("/{id}")
    public LocationResponseDto getLocationById(@PathVariable Long id) {
        return locationService.getLocationById(id);
    }

    @PutMapping("/{id}")
    public LocationResponseDto updateLocation(@PathVariable Long id,
                                              @Valid @RequestBody LocationRequestDto dto) {
        return locationService.updateLocation(id, dto);
    }

    @DeleteMapping("/{id}")
    public String deleteLocation(@PathVariable Long id) {
        locationService.deleteLocation(id);
        return "Location deleted successfully";
    }
}