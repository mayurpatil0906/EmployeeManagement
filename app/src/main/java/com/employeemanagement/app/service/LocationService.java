package com.employeemanagement.app.service;

import com.employeemanagement.app.dto.LocationRequestDto;
import com.employeemanagement.app.dto.LocationResponseDto;
import com.employeemanagement.app.entity.Location;
import com.employeemanagement.app.exception.ResourceNotFoundException;
import com.employeemanagement.app.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LocationService {

    private final LocationRepository locationRepository;

    public LocationService(LocationRepository locationRepository) {
        this.locationRepository = locationRepository;
    }

    public LocationResponseDto createLocation(LocationRequestDto dto) {
        Location location = new Location();
        location.setCity(dto.getCity());
        location.setState(dto.getState());
        location.setCountry(dto.getCountry());

        Location savedLocation = locationRepository.save(location);
        return mapToDto(savedLocation);
    }

    public List<LocationResponseDto> getAllLocations() {
        return locationRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public LocationResponseDto getLocationById(Long id) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Location not found with id: " + id));

        return mapToDto(location);
    }

    public LocationResponseDto updateLocation(Long id, LocationRequestDto dto) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Location not found with id: " + id));

        location.setCity(dto.getCity());
        location.setState(dto.getState());
        location.setCountry(dto.getCountry());

        Location updatedLocation = locationRepository.save(location);
        return mapToDto(updatedLocation);
    }

    public void deleteLocation(Long id) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Location not found with id: " + id));

        locationRepository.delete(location);
    }

    private LocationResponseDto mapToDto(Location location) {
        LocationResponseDto dto = new LocationResponseDto();
        dto.setLocationId(location.getLocationId());
        dto.setCity(location.getCity());
        dto.setState(location.getState());
        dto.setCountry(location.getCountry());
        return dto;
    }
}