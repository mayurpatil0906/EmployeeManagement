package com.employeemanagement.app.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "department")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dept_id")
    private Long deptId;

    @Column(name = "dept_name", nullable = false)
    private String deptName;

    @ManyToOne
    @JoinColumn(name = "location_id")
    private Location location;

    @Column(precision = 12, scale = 2)
    private BigDecimal budget;

//    @ManyToOne
//    @JoinColumn(name = "manager_id")
//    private Employee manager;

    public Department() {
    }

    public Department(Long deptId, String deptName, Location location, BigDecimal budget, Employee manager) {
        this.deptId = deptId;
        this.deptName = deptName;
        this.location = location;
        this.budget = budget;

    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public BigDecimal getBudget() {
        return budget;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

 
}