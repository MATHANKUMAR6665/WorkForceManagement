
package com.workforce.workforce_management.employee.mapper;

import com.workforce.workforce_management.Department.Entity.Department;
import com.workforce.workforce_management.employee.dto.EmployeeRequestDTO;
import com.workforce.workforce_management.employee.dto.EmployeeResponseDTO;
import com.workforce.workforce_management.employee.entity.Employee;

import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {

    public Employee toEntity(EmployeeRequestDTO dto) {

        Employee employee = new Employee();

        employee.setFirstName(dto.getFirstName());
        employee.setLastName(dto.getLastName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());

        return employee;
    }

    public EmployeeResponseDTO toResponseDTO(Employee employee) {

        Department department = employee.getDepartment();

        return new EmployeeResponseDTO(
                employee.getId(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getEmail(),
                employee.getPhone(),
                employee.isActive(),
                employee.getVersion(),
                department != null ? department.getId() : null,
                department != null ? department.getName() : null


        );
    }
}
