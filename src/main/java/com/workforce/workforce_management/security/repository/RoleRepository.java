package com.workforce.workforce_management.security.repository;

import com.workforce.workforce_management.security.entity.Role;
import com.workforce.workforce_management.security.enums.RoleName;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);

}