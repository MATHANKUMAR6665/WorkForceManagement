package com.workforce.workforce_management.leave.service;

import com.workforce.workforce_management.employee.entity.Employee;
import com.workforce.workforce_management.employee.repository.EmployeeRepository;
import com.workforce.workforce_management.leave.dto.LeaveBalanceResponseDTO;
import com.workforce.workforce_management.leave.dto.LeaveRequestDTO;
import com.workforce.workforce_management.leave.dto.LeaveResponseDTO;
import com.workforce.workforce_management.leave.entity.LeaveBalance;
import com.workforce.workforce_management.leave.entity.LeaveRequest;
import com.workforce.workforce_management.leave.enums.LeaveStatus;
import com.workforce.workforce_management.leave.repository.LeaveBalanceRepository;
import com.workforce.workforce_management.leave.repository.LeaveRequestRepository;
import com.workforce.workforce_management.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class LeaveService {

    private final LeaveRequestRepository leaveRequestRepository;
    private final LeaveBalanceRepository leaveBalanceRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveService(
            LeaveRequestRepository leaveRequestRepository,
            LeaveBalanceRepository leaveBalanceRepository,
            EmployeeRepository employeeRepository) {

        this.leaveRequestRepository = leaveRequestRepository;
        this.leaveBalanceRepository = leaveBalanceRepository;
        this.employeeRepository = employeeRepository;
    }
    @Transactional
    public LeaveResponseDTO applyLeave(LeaveRequestDTO dto) {

        // Step 1: Validate date range
        if (dto.getStartDate().isAfter(dto.getEndDate())) {
            throw new IllegalArgumentException(
                    "Start date cannot be after end date"
            );
        }

        // Step 2: Find employee
        Employee employee = employeeRepository.findById(dto.getEmployeeId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found")
                );

        // Step 3: Check overlapping leave requests
        boolean overlap =
                leaveRequestRepository
                        .existsByEmployee_IdAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                                employee.getId(),
                                List.of(LeaveStatus.PENDING, LeaveStatus.APPROVED),
                                dto.getEndDate(),
                                dto.getStartDate()
                        );

        if (overlap) {
            throw new IllegalArgumentException(
                    "Employee already has a pending or approved leave during these dates"
            );
        }

        // Step 4: Calculate total leave days (inclusive)
        int totalDays = (int) ChronoUnit.DAYS.between(
                dto.getStartDate(),
                dto.getEndDate()
        ) + 1;

        // Step 5: Create leave request
        LeaveRequest leaveRequest = new LeaveRequest();

        leaveRequest.setEmployee(employee);
        leaveRequest.setLeaveType(dto.getLeaveType());
        leaveRequest.setStartDate(dto.getStartDate());
        leaveRequest.setEndDate(dto.getEndDate());
        leaveRequest.setTotalDays(totalDays);
        leaveRequest.setReason(dto.getReason());
        leaveRequest.setStatus(LeaveStatus.PENDING);

        // Step 6: Save request
        LeaveRequest savedRequest =
                leaveRequestRepository.save(leaveRequest);

        // Step 7: Convert entity into response DTO
        LeaveResponseDTO response = new LeaveResponseDTO();

        response.setId(savedRequest.getId());
        response.setEmployeeId(employee.getId());
        response.setLeaveType(savedRequest.getLeaveType());
        response.setStartDate(savedRequest.getStartDate());
        response.setEndDate(savedRequest.getEndDate());
        response.setTotalDays(savedRequest.getTotalDays());
        response.setReason(savedRequest.getReason());
        response.setStatus(savedRequest.getStatus());

        return response;
    }
    @Transactional
    public LeaveResponseDTO approveLeave(Long leaveRequestId, String reviewer) {

        // Step 1: Find leave request
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Leave request not found")
                );

        // Step 2: Only pending requests can be approved
        if (leaveRequest.getStatus() != LeaveStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending leave requests can be approved"
            );
        }

        // Step 3: Find employee's leave balance for this leave type
        LeaveBalance leaveBalance = leaveBalanceRepository
                .findByEmployee_IdAndLeaveType(
                        leaveRequest.getEmployee().getId(),
                        leaveRequest.getLeaveType()
                )
                .orElseThrow(() ->
                        new ResourceNotFoundException("Leave balance not found")
                );

        // Step 4: Check available balance
        if (leaveBalance.getRemainingDays() < leaveRequest.getTotalDays()) {
            throw new IllegalStateException(
                    "Insufficient leave balance"
            );
        }

        // Step 5: Deduct leave days
        leaveBalance.setUsedDays(
                leaveBalance.getUsedDays() + leaveRequest.getTotalDays()
        );

        // Step 6: Update request status and reviewer details
        leaveRequest.setStatus(LeaveStatus.APPROVED);
        leaveRequest.setReviewedBy(reviewer);
        leaveRequest.setReviewedAt(java.time.LocalDateTime.now());

        // Step 7: Save changes
        leaveBalanceRepository.save(leaveBalance);
        LeaveRequest approvedRequest = leaveRequestRepository.save(leaveRequest);

        // Step 8: Return response
        LeaveResponseDTO response = new LeaveResponseDTO();

        response.setId(approvedRequest.getId());
        response.setEmployeeId(approvedRequest.getEmployee().getId());
        response.setLeaveType(approvedRequest.getLeaveType());
        response.setStartDate(approvedRequest.getStartDate());
        response.setEndDate(approvedRequest.getEndDate());
        response.setTotalDays(approvedRequest.getTotalDays());
        response.setReason(approvedRequest.getReason());
        response.setStatus(approvedRequest.getStatus());
        response.setReviewedBy(approvedRequest.getReviewedBy());
        response.setReviewedAt(approvedRequest.getReviewedAt());

        return response;
    }
    @Transactional
    public LeaveResponseDTO rejectLeave(
            Long leaveRequestId,
            String reviewer,
            String rejectionReason) {

        // Step 1: Find leave request
        LeaveRequest leaveRequest = leaveRequestRepository.findById(leaveRequestId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Leave request not found")
                );

        // Step 2: Only pending requests can be rejected
        if (leaveRequest.getStatus() != LeaveStatus.PENDING) {
            throw new IllegalStateException(
                    "Only pending leave requests can be rejected"
            );
        }

        // Step 3: Validate rejection reason
        if (rejectionReason == null || rejectionReason.isBlank()) {
            throw new IllegalArgumentException(
                    "Rejection reason is required"
            );
        }

        // Step 4: Update request details
        leaveRequest.setStatus(LeaveStatus.REJECTED);
        leaveRequest.setReviewedBy(reviewer);
        leaveRequest.setReviewedAt(java.time.LocalDateTime.now());
        leaveRequest.setRejectionReason(rejectionReason);

        // Step 5: Save request
        LeaveRequest rejectedRequest =
                leaveRequestRepository.save(leaveRequest);

        // Step 6: Convert to response DTO
        LeaveResponseDTO response = new LeaveResponseDTO();

        response.setId(rejectedRequest.getId());
        response.setEmployeeId(rejectedRequest.getEmployee().getId());
        response.setLeaveType(rejectedRequest.getLeaveType());
        response.setStartDate(rejectedRequest.getStartDate());
        response.setEndDate(rejectedRequest.getEndDate());
        response.setTotalDays(rejectedRequest.getTotalDays());
        response.setReason(rejectedRequest.getReason());
        response.setStatus(rejectedRequest.getStatus());
        response.setReviewedBy(rejectedRequest.getReviewedBy());
        response.setReviewedAt(rejectedRequest.getReviewedAt());
        response.setRejectionReason(rejectedRequest.getRejectionReason());

        return response;
    }
    @Transactional(readOnly = true)
    public List<LeaveResponseDTO> getEmployeeLeaveHistory(Long employeeId) {

        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found")
                );

        return leaveRequestRepository
                .findByEmployee_IdOrderByStartDateDesc(employee.getId())
                .stream()
                .map(leaveRequest -> {

                    LeaveResponseDTO response = new LeaveResponseDTO();

                    response.setId(leaveRequest.getId());
                    response.setEmployeeId(employee.getId());
                    response.setLeaveType(leaveRequest.getLeaveType());
                    response.setStartDate(leaveRequest.getStartDate());
                    response.setEndDate(leaveRequest.getEndDate());
                    response.setTotalDays(leaveRequest.getTotalDays());
                    response.setReason(leaveRequest.getReason());
                    response.setStatus(leaveRequest.getStatus());
                    response.setReviewedBy(leaveRequest.getReviewedBy());
                    response.setReviewedAt(leaveRequest.getReviewedAt());
                    response.setRejectionReason(
                            leaveRequest.getRejectionReason()
                    );

                    return response;
                })
                .toList();
    }
    @Transactional(readOnly = true)
    public List<LeaveBalanceResponseDTO> getEmployeeLeaveBalances(Long employeeId) {

        // Step 1: Verify employee exists
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Employee not found")
                );

        // Step 2: Retrieve all leave balances
        return leaveBalanceRepository.findByEmployee_Id(employee.getId())
                .stream()
                .map(balance -> {

                    // Step 3: Convert entity to DTO
                    LeaveBalanceResponseDTO response =
                            new LeaveBalanceResponseDTO();

                    response.setId(balance.getId());
                    response.setEmployeeId(employee.getId());
                    response.setLeaveType(balance.getLeaveType());
                    response.setTotalDays(balance.getTotalDays());
                    response.setUsedDays(balance.getUsedDays());
                    response.setRemainingDays(balance.getRemainingDays());

                    return response;
                })
                .toList();
    }
    @Transactional(readOnly = true)
    public List<LeaveResponseDTO> getPendingLeaveRequests() {

        return leaveRequestRepository
                .findByStatusOrderByStartDateAsc(LeaveStatus.PENDING)
                .stream()
                .map(leaveRequest -> {

                    LeaveResponseDTO response = new LeaveResponseDTO();

                    response.setId(leaveRequest.getId());
                    response.setEmployeeId(
                            leaveRequest.getEmployee().getId()
                    );
                    response.setLeaveType(leaveRequest.getLeaveType());
                    response.setStartDate(leaveRequest.getStartDate());
                    response.setEndDate(leaveRequest.getEndDate());
                    response.setTotalDays(leaveRequest.getTotalDays());
                    response.setReason(leaveRequest.getReason());
                    response.setStatus(leaveRequest.getStatus());

                    return response;
                })
                .toList();
    }
}