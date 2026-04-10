package com.employeemanagement.app.repository;

import com.employeemanagement.app.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location, Long> {
}
