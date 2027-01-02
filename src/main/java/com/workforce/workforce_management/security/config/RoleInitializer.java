package com.workforce.workforce_management.security.config;

import com.workforce.workforce_management.security.entity.Role;
import com.workforce.workforce_management.security.enums.RoleName;
import com.workforce.workforce_management.security.repository.RoleRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RoleInitializer {

    @Bean
    public CommandLineRunner initializeRoles(RoleRepository roleRepository) {

        return args -> {

            for (RoleName roleName : RoleName.values()) {

                if (roleRepository.findByName(roleName).isEmpty()) {

                    Role role = new Role(roleName);

                    roleRepository.save(role);
                }
            }

        };
    }
}