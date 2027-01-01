package com.workforce.workforce_management.employee.repository;

import com.workforce.workforce_management.employee.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee,Long> {
    Optional<Employee>findByEmail(String email);
    boolean existsByEmail(String email);
    List<Employee>findByActiveTrue();
    List<Employee>findByFirstNameContainingIgnoreCase(String firstname);
    List<Employee> findByLastNameContainingIgnoreCase(String name);
}
