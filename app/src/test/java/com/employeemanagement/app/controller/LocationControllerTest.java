package com.employeemanagement.app.controller;

import com.employeemanagement.app.dto.LocationRequestDto;
import com.employeemanagement.app.dto.LocationResponseDto;
import com.employeemanagement.app.service.LocationService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(LocationController.class)
public class LocationControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private LocationService locationService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateLocation() throws Exception {
        LocationRequestDto request = new LocationRequestDto();
        request.setCity("Pune");
        request.setState("Maharashtra");
        request.setCountry("India");

        LocationResponseDto response = new LocationResponseDto();
        response.setLocationId(1L);
        response.setCity("Pune");
        response.setState("Maharashtra");
        response.setCountry("India");

        when(locationService.createLocation(any(LocationRequestDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/locations")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.locationId").value(1))
                .andExpect(jsonPath("$.city").value("Pune"));
    }

    @Test
    void testGetAllLocations() throws Exception {
        LocationResponseDto response = new LocationResponseDto();
        response.setLocationId(1L);
        response.setCity("Pune");
        response.setState("Maharashtra");
        response.setCountry("India");

        when(locationService.getAllLocations()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/locations"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].city").value("Pune"));
    }

    @Test
    void testUpdateLocation() throws Exception {
        LocationRequestDto request = new LocationRequestDto();
        request.setCity("Mumbai");
        request.setState("Maharashtra");
        request.setCountry("India");

        LocationResponseDto response = new LocationResponseDto();
        response.setLocationId(1L);
        response.setCity("Mumbai");
        response.setState("Maharashtra");
        response.setCountry("India");

        when(locationService.updateLocation(eq(1L), any(LocationRequestDto.class))).thenReturn(response);

        mockMvc.perform(put("/api/locations/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.city").value("Mumbai"));
    }

    @Test
    void testDeleteLocation() throws Exception {
        doNothing().when(locationService).deleteLocation(1L);

        mockMvc.perform(delete("/api/locations/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Location deleted successfully"));
    }
}