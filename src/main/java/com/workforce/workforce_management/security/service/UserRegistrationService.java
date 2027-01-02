package com.workforce.workforce_management.security.service;

import com.workforce.workforce_management.employee.entity.Employee;
import com.workforce.workforce_management.employee.repository.EmployeeRepository;

import com.workforce.workforce_management.security.dto.RegisterRequestDTO;
import com.workforce.workforce_management.security.dto.RegisterResponseDTO;
import com.workforce.workforce_management.security.entity.Role;
import com.workforce.workforce_management.security.entity.UserAccount;
import com.workforce.workforce_management.security.enums.RoleName;
import com.workforce.workforce_management.security.repository.RoleRepository;
import com.workforce.workforce_management.security.repository.UserAccountRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class UserRegistrationService {

    private final UserAccountRepository userAccountRepository;
    private final EmployeeRepository employeeRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserRegistrationService(
            UserAccountRepository userAccountRepository,
            EmployeeRepository employeeRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        this.userAccountRepository = userAccountRepository;
        this.employeeRepository = employeeRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public RegisterResponseDTO register(RegisterRequestDTO dto) {

        // Step 1: Check duplicate email
        if (userAccountRepository.existsByEmail(dto.getEmail())) {
            throw new IllegalArgumentException(
                    "An account already exists with this email"
            );
        }

        // Step 2: Find employee
        Employee employee = employeeRepository
                .findById(dto.getEmployeeId())
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Employee not found"
                        )
                );

        // Step 3: Check whether employee already has an account
        if (userAccountRepository.existsByEmployee_Id(employee.getId())) {
            throw new IllegalArgumentException(
                    "This employee already has a login account"
            );
        }

        // Step 4: Find default role
        Role employeeRole = roleRepository
                .findByName(RoleName.EMPLOYEE)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "EMPLOYEE role is not initialized"
                        )
                );

        // Step 5: Create user account
        UserAccount userAccount = new UserAccount();

        userAccount.setEmail(dto.getEmail().trim().toLowerCase());
        userAccount.setPassword(
                passwordEncoder.encode(dto.getPassword())
        );
        userAccount.setEmployee(employee);
        userAccount.setEnabled(true);
        userAccount.setRoles(Set.of(employeeRole));

        // Step 6: Save account
        UserAccount savedAccount =
                userAccountRepository.save(userAccount);

        // Step 7: Return safe response
        return new RegisterResponseDTO(
                savedAccount.getId(),
                savedAccount.getEmail(),
                "Account registered successfully"
        );
    }
}