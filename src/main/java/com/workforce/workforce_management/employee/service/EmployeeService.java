package com.workforce.workforce_management.employee.service;

import com.workforce.workforce_management.Common.exception.DuplicateResourceException;
import com.workforce.workforce_management.Department.Entity.Department;
import com.workforce.workforce_management.Department.repository.DepartmentRepository;
import com.workforce.workforce_management.audit.service.AuditService;
import com.workforce.workforce_management.employee.dto.EmployeeRequestDTO;
import com.workforce.workforce_management.employee.dto.EmployeeResponseDTO;
import com.workforce.workforce_management.employee.dto.EmployeeUpdateRequestDTO;
import com.workforce.workforce_management.employee.entity.Employee;
import com.workforce.workforce_management.employee.mapper.EmployeeMapper;
import com.workforce.workforce_management.employee.repository.EmployeeRepository;
import com.workforce.workforce_management.exception.ResourceNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    private EmployeeRepository employeeRepository;
    private AuditService auditService;
    private EmployeeMapper employeeMapper;
    private final DepartmentRepository departmentRepository;
    private static final Logger log =
            LoggerFactory.getLogger(EmployeeService.class);
    public EmployeeService(EmployeeRepository employeeRepository,
                           AuditService auditService,EmployeeMapper employeeMapper,
                           DepartmentRepository departmentRepository
                           ){
        this.employeeRepository=employeeRepository;
        this.auditService=auditService;
        this.employeeMapper=employeeMapper;
        this.departmentRepository=departmentRepository;
    }
    public String getMessage(){
        return "WorkForce Management is running";
    }



    public EmployeeResponseDTO createEmployee(EmployeeRequestDTO employeeRequestDTO){

        log.info("Starting employee creation");
        Employee employee=employeeMapper.toEntity(employeeRequestDTO);
        if (employeeRepository.existsByEmail(employeeRequestDTO.getEmail())) {
            throw new DuplicateResourceException(
                    "Employee already exists with this email"
            );
        }
        Employee savedEmployee=employeeRepository.save(employee);
        log.info("Employee created successfully with ID: {}",
                savedEmployee.getId());
        auditService.recordAction(
                "EMPLOYEE",
                savedEmployee.getId(),
                "CREATE",
                "SYSTEM"
        );
        return employeeMapper.toResponseDTO(savedEmployee);
    }
    public Optional<EmployeeResponseDTO> getEmployeeById(Long id) {

        return Optional.of(employeeRepository.findById(id)
                .map(employeeMapper::toResponseDTO).orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found with ID: " + id
                        )
                ));
    }
    public List<Employee>getAllEmployee(){
        return employeeRepository.findAll();
    }
    public void deleteEmployeeById(Long id){
        employeeRepository.deleteById(id);
    }

    public Optional<Employee> getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email);
    }

    public boolean emailExists(String email) {
        return employeeRepository.existsByEmail(email);
    }

    public List<Employee> getActiveEmployees() {
        return employeeRepository.findByActiveTrue();
    }

    public List<EmployeeResponseDTO> searchEmployees1(String lastName) {

        return employeeRepository
                .findByLastNameContainingIgnoreCase(lastName)
                .stream()
                .map(employeeMapper::toResponseDTO)
                .toList();
    }


    @Transactional
    public Employee updateEmployeeDetails(
            Long id,
            String firstName,
            String lastName) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found")
                );


        employee.setFirstName(firstName);
        employee.setLastName(lastName);

        return employee;
    }


    @Transactional
    public EmployeeResponseDTO updateEmployee(
            Long id,
            EmployeeUpdateRequestDTO request) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Employee not found")
                );
        if (!employee.getVersion().equals(request.getVersion())) {
            throw new ObjectOptimisticLockingFailureException(
                    Employee.class,
                    employee.getId()
            );
        }
        employee.setFirstName(request.getFirstName());
        employee.setLastName(request.getLastName());
        employee.setPhone(request.getPhone());

        return employeeMapper.toResponseDTO(employee);
    }

    @Transactional
    public EmployeeResponseDTO assignDepartment(
            Long employeeId,
            Long departmentId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee not found: " + employeeId
                        )
                );

        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department not found: " + departmentId
                        )
                );

        employee.setDepartment(department);

        return employeeMapper.toResponseDTO(employee);
    }


    public Page<EmployeeResponseDTO> getEmployees(
            int page,
            int size,
            String sortBy,
            String direction) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Employee> employeePage =
                employeeRepository.findAll(pageable);

        return employeePage.map(employeeMapper::toResponseDTO);
    }


}
