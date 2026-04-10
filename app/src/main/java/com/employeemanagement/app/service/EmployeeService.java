package com.employeemanagement.app.service;

import com.employeemanagement.app.dto.EmployeeRequestDto;
import com.employeemanagement.app.dto.EmployeeResponseDto;
import com.employeemanagement.app.entity.Department;
import com.employeemanagement.app.entity.Employee;
import com.employeemanagement.app.exception.ResourceNotFoundException;
import com.employeemanagement.app.repository.DepartmentRepository;
import com.employeemanagement.app.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository,
                           DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
    }

    public EmployeeResponseDto createEmployee(EmployeeRequestDto dto) {
        Department department = null;
        Employee manager = null;

        if (dto.getDeptId() != null) {
            department = departmentRepository.findById(dto.getDeptId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + dto.getDeptId()));
        }

        if (dto.getManagerId() != null) {
            manager = employeeRepository.findById(dto.getManagerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Manager not found with id: " + dto.getManagerId()));
        }

        Employee employee = new Employee();
        employee.setEmpName(dto.getEmpName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setDepartment(department);
        employee.setManager(manager);
        employee.setSalary(dto.getSalary());
        employee.setHireDate(dto.getHireDate());
        employee.setStatus(dto.getStatus());

        Employee savedEmployee = employeeRepository.save(employee);
        return mapToDto(savedEmployee);
    }

    public List<EmployeeResponseDto> getAllEmployees() {
        return employeeRepository.findAll()
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public EmployeeResponseDto getEmployeeById(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        return mapToDto(employee);
    }

    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto dto) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        Department department = null;
        Employee manager = null;

        if (dto.getDeptId() != null) {
            department = departmentRepository.findById(dto.getDeptId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found with id: " + dto.getDeptId()));
        }

        if (dto.getManagerId() != null) {
            manager = employeeRepository.findById(dto.getManagerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Manager not found with id: " + dto.getManagerId()));
        }

        employee.setEmpName(dto.getEmpName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setDepartment(department);
        employee.setManager(manager);
        employee.setSalary(dto.getSalary());
        employee.setHireDate(dto.getHireDate());
        employee.setStatus(dto.getStatus());

        Employee updatedEmployee = employeeRepository.save(employee);
        return mapToDto(updatedEmployee);
    }

    public void deleteEmployee(Long id) {
        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        employeeRepository.delete(employee);
    }

    public List<EmployeeResponseDto> getEmployeesByStatus(String status) {
        return employeeRepository.findByStatus(status)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<EmployeeResponseDto> getEmployeesByDepartment(Long deptId) {
        return employeeRepository.findByDepartmentDeptId(deptId)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private EmployeeResponseDto mapToDto(Employee employee) {
        EmployeeResponseDto dto = new EmployeeResponseDto();

        dto.setEmpId(employee.getEmpId());
        dto.setEmpName(employee.getEmpName());
        dto.setEmail(employee.getEmail());
        dto.setPhone(employee.getPhone());

        if (employee.getDepartment() != null) {
            dto.setDeptId(employee.getDepartment().getDeptId());
            dto.setDeptName(employee.getDepartment().getDeptName());
        } else {
            dto.setDeptId(null);
            dto.setDeptName(null);
        }

        if (employee.getManager() != null) {
            dto.setManagerId(employee.getManager().getEmpId());
            dto.setManagerName(employee.getManager().getEmpName());
        } else {
            dto.setManagerId(null);
            dto.setManagerName(null);
        }

        dto.setSalary(employee.getSalary());
        dto.setHireDate(employee.getHireDate());
        dto.setStatus(employee.getStatus());

        return dto;
    }
}