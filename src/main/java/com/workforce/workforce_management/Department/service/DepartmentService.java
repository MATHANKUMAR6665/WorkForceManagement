
package com.workforce.workforce_management.Department.service;

import com.workforce.workforce_management.Common.exception.DuplicateResourceException;
import com.workforce.workforce_management.Department.dto.DepartmentDetailResponseDTO;
import com.workforce.workforce_management.Department.dto.DepartmentRequestDTO;
import com.workforce.workforce_management.Department.dto.DepartmentResponseDTO;
import com.workforce.workforce_management.Department.Entity.Department;
import com.workforce.workforce_management.Department.repository.DepartmentRepository;

import com.workforce.workforce_management.employee.dto.EmployeeSummaryDTO;
import com.workforce.workforce_management.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public DepartmentResponseDTO createDepartment(
            DepartmentRequestDTO request) {

        if (departmentRepository.existsByName(request.getName())) {
            throw new DuplicateResourceException(
                    "Department already exists with this name"
            );

        }

        Department department = new Department();
        department.setName(request.getName());
        department.setDescription(request.getDescription());

        Department saved = departmentRepository.save(department);

        return toDTO(saved);
    }

    public List<DepartmentResponseDTO> getAllDepartments() {
        return departmentRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    private DepartmentResponseDTO toDTO(Department department) {
        return new DepartmentResponseDTO(
                department.getId(),
                department.getName(),
                department.getDescription()
        );
    }

    @Transactional(readOnly = true)
    public DepartmentDetailResponseDTO getDepartmentWithEmployees(
            Long departmentId) {

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found with ID: " + departmentId
                        )
                );

        List<EmployeeSummaryDTO> employeeDTOs =
                department.getEmployees()
                        .stream()
                        .map(employee -> new EmployeeSummaryDTO(
                                employee.getId(),
                                employee.getFirstName(),
                                employee.getLastName(),
                                employee.getEmail()
                        ))
                        .toList();

        return new DepartmentDetailResponseDTO(
                department.getId(),
                department.getName(),
                department.getDescription(),
                employeeDTOs
        );
    }

}
