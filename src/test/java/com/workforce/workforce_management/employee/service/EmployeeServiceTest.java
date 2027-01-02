
package com.workforce.workforce_management.employee.service;

import com.workforce.workforce_management.Common.exception.DuplicateResourceException;
import com.workforce.workforce_management.employee.dto.EmployeeRequestDTO;
import com.workforce.workforce_management.employee.dto.EmployeeResponseDTO;
import com.workforce.workforce_management.employee.entity.Employee;
import com.workforce.workforce_management.employee.repository.EmployeeRepository;
import com.workforce.workforce_management.employee.mapper.EmployeeMapper;
import com.workforce.workforce_management.audit.service.AuditService;

import com.workforce.workforce_management.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Mock
    private EmployeeMapper employeeMapper;

    @Mock
    private AuditService auditService;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testEmployeeServiceExists() {

        assertNotNull(employeeService);
    }
    @Test
    void shouldRejectDuplicateEmployeeEmail() {

        EmployeeRequestDTO dto = new EmployeeRequestDTO();

        dto.setEmail("john@example.com");

        when(employeeRepository.existsByEmail(
                "john@example.com"
        )).thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> employeeService.createEmployee(dto)
        );

        verify(employeeRepository, never()).save(any(Employee.class));
    }
    @Test
    void shouldCreateEmployeeSuccessfully() {

        EmployeeRequestDTO dto = new EmployeeRequestDTO();
        dto.setFirstName("John");
        dto.setLastName("Doe");
        dto.setEmail("john@example.com");
        dto.setPhone("9876543210");

        Employee employee = new Employee();
        employee.setFirstName("John");
        employee.setLastName("Doe");
        employee.setEmail("john@example.com");
        employee.setPhone("9876543210");

        Employee savedEmployee = new Employee();
        savedEmployee.setId(1L);
        savedEmployee.setFirstName("John");
        savedEmployee.setLastName("Doe");
        savedEmployee.setEmail("john@example.com");
        savedEmployee.setPhone("9876543210");

        EmployeeResponseDTO responseDTO =
                new EmployeeResponseDTO();

        when(employeeRepository.existsByEmail(dto.getEmail()))
                .thenReturn(false);

        when(employeeMapper.toEntity(dto))
                .thenReturn(employee);

        when(employeeRepository.save(employee))
                .thenReturn(savedEmployee);

        when(employeeMapper.toResponseDTO(savedEmployee))
                .thenReturn(responseDTO);

        EmployeeResponseDTO result =
                employeeService.createEmployee(dto);

        assertNotNull(result);

        verify(employeeRepository).save(employee);

        verify(auditService).recordAction(
                "EMPLOYEE", 1L, "CREATE", "SYSTEM"
        );
    }
    @Test
    void shouldThrowExceptionWhenEmployeeNotFound() {

        when(employeeRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> employeeService.getEmployeeById(99L)
        );
    }

    @Test
    void shouldDeleteEmployeeSuccessfully() {

        Long employeeId = 1L;

        employeeService.deleteEmployeeById(employeeId);

        verify(employeeRepository).deleteById(employeeId);
    }
}
