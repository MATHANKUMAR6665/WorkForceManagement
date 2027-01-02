package com.workforce.workforce_management.security.entity;

import com.workforce.workforce_management.security.enums.RoleName;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false, unique = true, length = 30)
    private RoleName name;

    public Role() {
    }

    public Role(RoleName name) {
        this.name = name;
    }



}