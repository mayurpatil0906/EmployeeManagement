package com.employeemanagement.app.controller;

import com.employeemanagement.app.dto.DepartmentRequestDto;
import com.employeemanagement.app.dto.DepartmentResponseDto;
import com.employeemanagement.app.service.DepartmentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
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

@WebMvcTest(DepartmentController.class)
public class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DepartmentService departmentService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateDepartment() throws Exception {
        DepartmentRequestDto request = new DepartmentRequestDto();
        request.setDeptName("IT");
        request.setLocationId(1L);
        request.setBudget(new BigDecimal("500000"));

        DepartmentResponseDto response = new DepartmentResponseDto();
        response.setDeptId(1L);
        response.setDeptName("IT");
        response.setLocationId(1L);
        response.setLocationName("Pune, Maharashtra, India");
        response.setBudget(new BigDecimal("500000"));

        when(departmentService.createDepartment(any(DepartmentRequestDto.class))).thenReturn(response);

        mockMvc.perform(post("/api/departments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deptName").value("IT"));
    }

    @Test
    void testGetAllDepartments() throws Exception {
        DepartmentResponseDto response = new DepartmentResponseDto();
        response.setDeptId(1L);
        response.setDeptName("IT");
        response.setLocationId(1L);
        response.setLocationName("Pune, Maharashtra, India");
        response.setBudget(new BigDecimal("500000"));

        when(departmentService.getAllDepartments()).thenReturn(List.of(response));

        mockMvc.perform(get("/api/departments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].deptName").value("IT"));
    }

    @Test
    void testUpdateDepartment() throws Exception {
        DepartmentRequestDto request = new DepartmentRequestDto();
        request.setDeptName("HR");
        request.setLocationId(1L);
        request.setBudget(new BigDecimal("300000"));

        DepartmentResponseDto response = new DepartmentResponseDto();
        response.setDeptId(1L);
        response.setDeptName("HR");
        response.setLocationId(1L);
        response.setLocationName("Pune, Maharashtra, India");
        response.setBudget(new BigDecimal("300000"));

        when(departmentService.updateDepartment(eq(1L), any(DepartmentRequestDto.class))).thenReturn(response);

        mockMvc.perform(put("/api/departments/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.deptName").value("HR"));
    }

    @Test
    void testDeleteDepartment() throws Exception {
        doNothing().when(departmentService).deleteDepartment(1L);

        mockMvc.perform(delete("/api/departments/1"))
                .andExpect(status().isOk())
                .andExpect(content().string("Department deleted successfully"));
    }
}