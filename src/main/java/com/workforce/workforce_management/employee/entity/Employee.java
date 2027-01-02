
package com.workforce.workforce_management.employee.entity;

import com.workforce.workforce_management.Common.entity.BaseAuditableEntity;
import com.workforce.workforce_management.Department.Entity.Department;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(
        name = "employees",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_employee_email",
                        columnNames = "email"
                )
        }
)
public class Employee extends BaseAuditableEntity {
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "department_id")
    @Getter
    @Setter
    private Department department;
    @Getter
    @Id
    @Setter
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Getter
    @Setter
    @Column(name = "first_name", nullable = false, length = 150)
    private String firstName;

    @Setter
    @Getter
    @Column(name = "last_name", nullable = false, length = 150)
    private String lastName;

    @Setter
    @Getter
    @Column(nullable = false, length = 150)
    private String email;

    @Setter
    @Getter
    @Column(nullable = false, length = 10)
    private String phone;

    @Setter
    @Getter
    @Column(name = "is_active", nullable = false)
    private boolean active = true;
    @Version
    @Getter
    @Setter
    private Long version;
    public Employee() {
    }


}
