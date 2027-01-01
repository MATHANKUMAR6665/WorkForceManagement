package com.workforce.workforce_management.employee.controller;

import com.workforce.workforce_management.Common.dto.ApiResponse;
import com.workforce.workforce_management.employee.dto.EmployeeRequestDTO;
import com.workforce.workforce_management.employee.dto.EmployeeResponseDTO;
import com.workforce.workforce_management.employee.dto.EmployeeUpdateRequestDTO;
import com.workforce.workforce_management.employee.entity.Employee;
import com.workforce.workforce_management.employee.mapper.EmployeeMapper;
import com.workforce.workforce_management.employee.repository.EmployeeRepository;
import com.workforce.workforce_management.employee.service.EmployeeNotificationManager;
import com.workforce.workforce_management.employee.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;
    private final EmployeeNotificationManager notificationManager;
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeController(EmployeeService employeeService, EmployeeNotificationManager employeeNotificationManager, EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeService = employeeService;

        this.notificationManager = employeeNotificationManager;
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }



    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeResponseDTO>> createEmployee(
            @Valid @RequestBody EmployeeRequestDTO requestDTO) {

        EmployeeResponseDTO employee =
                employeeService.createEmployee(requestDTO);

        ApiResponse<EmployeeResponseDTO> response =
                new ApiResponse<>(
                        true,
                        "Employee created successfully",
                        employee
                );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }



    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> getEmployeeById(
            @PathVariable Long id) {

        return employeeService.getEmployeeById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    public List<EmployeeResponseDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toResponseDTO)
                .toList();
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void>deleteEmployees(@PathVariable Long id){
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/by-email/{email}")
    public ResponseEntity<Employee> getByEmail(
            @PathVariable String email) {

        return employeeService.getEmployeeByEmail(email)
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                        ResponseEntity.notFound().build()
                );
    }

    @GetMapping("/active")
    public ResponseEntity<List<Employee>> getActiveEmployees() {

        return ResponseEntity.ok(
                employeeService.getActiveEmployees()
        );
    }


    @PutMapping("/{id}/name")
    public ResponseEntity<Employee> updateEmployeeName(
            @PathVariable Long id,
            @RequestParam String firstName,String lastName) {

        Employee updatedEmployee =
                employeeService.updateEmployeeDetails(id, firstName,lastName);

        return ResponseEntity.ok(updatedEmployee);
    }
    @PutMapping("/{id}")
    public ResponseEntity<EmployeeResponseDTO> updateEmployee(
            @PathVariable Long id,
            @RequestBody EmployeeUpdateRequestDTO request) {

        return ResponseEntity.ok(
                employeeService.updateEmployee(id, request)
        );
    }

    @PutMapping("/{employeeId}/department/{departmentId}")
    public ResponseEntity<EmployeeResponseDTO> assignDepartment(
            @PathVariable Long employeeId,
            @PathVariable Long departmentId) {

        return ResponseEntity.ok(
                employeeService.assignDepartment(
                        employeeId,
                        departmentId
                )
        );
    }


    @GetMapping("/paged")
    public ResponseEntity<Page<EmployeeResponseDTO>> getEmployees(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return ResponseEntity.ok(
                employeeService.getEmployees(
                        page, size, sortBy, direction
                )
        );
    }

}
