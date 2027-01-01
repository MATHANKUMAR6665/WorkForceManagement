
package com.workforce.workforce_management.Department.controller;

import com.workforce.workforce_management.Department.dto.DepartmentDetailResponseDTO;
import com.workforce.workforce_management.Department.dto.DepartmentRequestDTO;
import com.workforce.workforce_management.Department.dto.DepartmentResponseDTO;
import com.workforce.workforce_management.Department.service.DepartmentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PostMapping
    public ResponseEntity<DepartmentResponseDTO> createDepartment(
            @Valid @RequestBody DepartmentRequestDTO request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(departmentService.createDepartment(request));
    }

    @GetMapping
    public ResponseEntity<List<DepartmentResponseDTO>> getAllDepartments() {
        return ResponseEntity.ok(
                departmentService.getAllDepartments()
        );
    }
    @GetMapping("/{id}/employees")
    public ResponseEntity<DepartmentDetailResponseDTO>
    getDepartmentWithEmployees(@PathVariable Long id) {

        return ResponseEntity.ok(
                departmentService.getDepartmentWithEmployees(id)
        );
    }
}
