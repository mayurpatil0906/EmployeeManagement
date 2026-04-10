package com.employeemanagement.app.service;

import com.employeemanagement.app.dto.DepartmentRequestDto;
import com.employeemanagement.app.dto.DepartmentResponseDto;
import com.employeemanagement.app.entity.Department;
import com.employeemanagement.app.entity.Employee;
import com.employeemanagement.app.entity.Location;
import com.employeemanagement.app.exception.ResourceNotFoundException;
import com.employeemanagement.app.repository.DepartmentRepository;
import com.employeemanagement.app.repository.EmployeeRepository;
import com.employeemanagement.app.repository.LocationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;
    private final LocationRepository locationRepository;

    public DepartmentService(DepartmentRepository departmentRepository,
                             LocationRepository locationRepository) {
        this.departmentRepository = departmentRepository;
        this.locationRepository = locationRepository;
    }

    public DepartmentResponseDto createDepartment(DepartmentRequestDto dto) {
        Location location = null;

        if (dto.getLocationId() != null) {
            location = locationRepository.findById(dto.getLocationId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Location not found with id: " + dto.getLocationId()));
        }

        Department department = new Department();
        department.setDeptName(dto.getDeptName());
        department.setLocation(location);
        department.setBudget(dto.getBudget());

        Department savedDepartment = departmentRepository.save(department);
        return mapToDto(savedDepartment);
    }

    public List<DepartmentResponseDto> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public DepartmentResponseDto getDepartmentById(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + id));

        return mapToDto(department);
    }

    public DepartmentResponseDto updateDepartment(Long id, DepartmentRequestDto dto) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + id));

        Location location = null;

        if (dto.getLocationId() != null) {
            location = locationRepository.findById(dto.getLocationId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Location not found with id: " + dto.getLocationId()));
        }

        department.setDeptName(dto.getDeptName());
        department.setLocation(location);
        department.setBudget(dto.getBudget());

        Department updatedDepartment = departmentRepository.save(department);
        return mapToDto(updatedDepartment);
    }

    public void deleteDepartment(Long id) {
        Department department = departmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + id));

        departmentRepository.delete(department);
    }

    private DepartmentResponseDto mapToDto(Department department) {
        DepartmentResponseDto dto = new DepartmentResponseDto();

        dto.setDeptId(department.getDeptId());
        dto.setDeptName(department.getDeptName());
        dto.setBudget(department.getBudget());

        if (department.getLocation() != null) {
            dto.setLocationId(department.getLocation().getLocationId());
            dto.setLocationName(
                    department.getLocation().getCity() + ", " +
                    department.getLocation().getState() + ", " +
                    department.getLocation().getCountry()
            );
        } else {
            dto.setLocationId(null);
            dto.setLocationName(null);
        }

        return dto;
    }
}