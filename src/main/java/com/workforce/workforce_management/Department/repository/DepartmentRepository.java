package com.workforce.workforce_management.Department.repository;

import com.workforce.workforce_management.Department.Entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepository extends JpaRepository<Department,Long> {
    Optional<Department> findByName(String name);
    boolean existsByName(String name);
}
