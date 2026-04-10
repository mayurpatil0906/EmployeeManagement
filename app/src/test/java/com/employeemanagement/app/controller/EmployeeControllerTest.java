package com.employeemanagement.app.controller;

import com.employeemanagement.app.dto.EmployeeRequestDto;
import com.employeemanagement.app.dto.EmployeeResponseDto;
import com.employeemanagement.app.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(EmployeeController.class)
public class EmployeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateEmployee() throws Exception {
        EmployeeRequestDto request = new EmployeeRequestDto();
        request.setEmpName("Mayur");
        request.setEmail("mayur@gmail.com");
        request.setPhone("9876543210");
        request.setDeptId(1L);
        request.setSalary(new BigDecimal("45000"));
        request.setHireDate(LocalDate.parse("2026-03-31"));
        request.setStatus("ACTIVE");

        EmployeeResponseDto response = new EmployeeResponseDto();
        response.setEmpId(1L);
        response.setEmpName("Mayur");

        when(employeeService.createEmployee(any())).thenReturn(response);

        mockMvc.perform(post("/api/employees")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.empName").value("Mayur"));
    }
}