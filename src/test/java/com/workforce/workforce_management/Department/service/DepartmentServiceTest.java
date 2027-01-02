package com.workforce.workforce_management.Department.service;

import com.workforce.workforce_management.Department.Entity.Department;
import com.workforce.workforce_management.Department.dto.DepartmentRequestDTO;
import com.workforce.workforce_management.Department.repository.DepartmentRepository;
import com.workforce.workforce_management.Common.exception.DuplicateResourceException;

import com.workforce.workforce_management.employee.entity.Employee;
import com.workforce.workforce_management.exception.ResourceNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentService departmentService;
    @Test
    void shouldCreateDepartmentSuccessfully() {

        DepartmentRequestDTO request = new DepartmentRequestDTO();
        request.setName("Engineering");
        request.setDescription("Software Development Department");

        when(departmentRepository.existsByName("Engineering"))
                .thenReturn(false);

        Department savedDepartment = new Department();
        savedDepartment.setId(1L);
        savedDepartment.setName("Engineering");
        savedDepartment.setDescription("Software Development Department");

        when(departmentRepository.save(any(Department.class)))
                .thenReturn(savedDepartment);

        var response = departmentService.createDepartment(request);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("Engineering", response.getName());
        assertEquals(
                "Software Development Department",
                response.getDescription()
        );

        verify(departmentRepository).existsByName("Engineering");
        verify(departmentRepository).save(any(Department.class));
    }
    @Test
    void shouldThrowExceptionWhenDepartmentAlreadyExists() {

        DepartmentRequestDTO request = new DepartmentRequestDTO();
        request.setName("Engineering");
        request.setDescription("Software Development Department");

        when(departmentRepository.existsByName("Engineering"))
                .thenReturn(true);

        assertThrows(
                DuplicateResourceException.class,
                () -> departmentService.createDepartment(request)
        );

        verify(departmentRepository).existsByName("Engineering");

        verify(departmentRepository, never())
                .save(any(Department.class));
    }
    @Test
    void shouldGetAllDepartmentsSuccessfully() {

        Department d1 = new Department();
        d1.setId(1L);
        d1.setName("Engineering");
        d1.setDescription("Software Development");

        Department d2 = new Department();
        d2.setId(2L);
        d2.setName("HR");
        d2.setDescription("Human Resources");

        when(departmentRepository.findAll())
                .thenReturn(List.of(d1, d2));

        var response = departmentService.getAllDepartments();

        assertNotNull(response);
        assertEquals(2, response.size());

        assertEquals("Engineering", response.get(0).getName());
        assertEquals("HR", response.get(1).getName());

        verify(departmentRepository).findAll();
    }
    @Test
    void shouldGetDepartmentWithEmployeesSuccessfully() {

        Department department = new Department();
        department.setId(1L);
        department.setName("Engineering");
        department.setDescription("Software Development");

        Employee employee = new Employee();
        employee.setId(101L);
        employee.setFirstName("Mathan");
        employee.setLastName("Kumar");
        employee.setEmail("mathan@example.com");

        department.getEmployees().add(employee);

        when(departmentRepository.findById(1L))
                .thenReturn(Optional.of(department));

        var response =
                departmentService.getDepartmentWithEmployees(1L);

        assertNotNull(response);

        assertEquals(1L, response.getId());
        assertEquals("Engineering", response.getName());

        assertEquals(1, response.getEmployees().size());

        assertEquals(
                "Mathan",
                response.getEmployees().get(0).getFirstName()
        );

        verify(departmentRepository).findById(1L);
    }
    @Test
    void shouldThrowExceptionWhenDepartmentNotFound() {

        Long departmentId = 99L;

        when(departmentRepository.findById(departmentId))
                .thenReturn(Optional.empty());

        assertThrows(
                ResourceNotFoundException.class,
                () -> departmentService
                        .getDepartmentWithEmployees(departmentId)
        );

        verify(departmentRepository).findById(departmentId);
    }
}