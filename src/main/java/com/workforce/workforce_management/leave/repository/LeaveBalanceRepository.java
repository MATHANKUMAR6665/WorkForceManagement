package com.workforce.workforce_management.leave.repository;

import com.workforce.workforce_management.leave.entity.LeaveBalance;
import com.workforce.workforce_management.leave.enums.LeaveType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveBalanceRepository
        extends JpaRepository<LeaveBalance, Long> {

    // Get all leave balances for an employee
    List<LeaveBalance> findByEmployee_Id(Long employeeId);

    // Get a particular leave balance for an employee
    Optional<LeaveBalance> findByEmployee_IdAndLeaveType(
            Long employeeId,
            LeaveType leaveType
    );

    // Check whether a balance record already exists
    boolean existsByEmployee_IdAndLeaveType(
            Long employeeId,
            LeaveType leaveType
    );
}