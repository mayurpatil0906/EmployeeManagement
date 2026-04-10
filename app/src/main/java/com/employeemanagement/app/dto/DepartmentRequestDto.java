package com.employeemanagement.app.dto;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class DepartmentRequestDto {

    @NotBlank
    private String deptName;

    private Long locationId;
    private BigDecimal budget;
//    private Long managerId;

    public DepartmentRequestDto() {
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }


}