package com.workforce.workforce_management.leave.entity;

import com.workforce.workforce_management.employee.entity.Employee;
import com.workforce.workforce_management.leave.enums.LeaveType;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(
        name = "leave_balances",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_employee_leave_type",
                        columnNames = {"employee_id", "leave_type"}
                )
        }
)
public class LeaveBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    @Enumerated(EnumType.STRING)
    @Column(name = "leave_type", nullable = false)
    private LeaveType leaveType;

    @Column(name = "total_days", nullable = false)
    private Integer totalDays;

    @Column(name = "used_days", nullable = false)
    private Integer usedDays = 0;

    @Version
    private Long version;

    public LeaveBalance() {
    }

    // Generate getters and setters

    public Integer getRemainingDays() {
        return totalDays - usedDays;
    }
}