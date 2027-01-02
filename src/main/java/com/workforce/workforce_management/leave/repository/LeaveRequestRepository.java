package com.workforce.workforce_management.leave.repository;

import com.workforce.workforce_management.leave.entity.LeaveRequest;
import com.workforce.workforce_management.leave.enums.LeaveStatus;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LeaveRequestRepository
        extends JpaRepository<LeaveRequest, Long> {

    // Get all leave requests submitted by an employee
    List<LeaveRequest> findByEmployee_IdOrderByStartDateDesc(Long employeeId);

    // Get leave requests by employee and status
    List<LeaveRequest> findByEmployee_IdAndStatus(
            Long employeeId,
            LeaveStatus status
    );

    // Get all pending leave requests
    List<LeaveRequest> findByStatusOrderByStartDateAsc(
            LeaveStatus status
    );

    // Check whether an employee has an overlapping active request
    boolean existsByEmployee_IdAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            Long employeeId,
            List<LeaveStatus> statuses,
            java.time.LocalDate requestedEndDate,
            java.time.LocalDate requestedStartDate
    );
}