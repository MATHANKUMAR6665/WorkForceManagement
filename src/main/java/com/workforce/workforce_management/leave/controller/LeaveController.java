package com.workforce.workforce_management.leave.controller;

import com.workforce.workforce_management.leave.dto.LeaveRequestDTO;
import com.workforce.workforce_management.leave.dto.LeaveResponseDTO;
import com.workforce.workforce_management.leave.dto.LeaveBalanceResponseDTO;
import com.workforce.workforce_management.leave.dto.LeaveReviewDTO;
import com.workforce.workforce_management.leave.service.LeaveService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    // Apply for leave
    @PostMapping("/apply")
    public ResponseEntity<LeaveResponseDTO> applyLeave(
            @Valid @RequestBody LeaveRequestDTO dto) {

        LeaveResponseDTO response = leaveService.applyLeave(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Approve leave
    @PutMapping("/{id}/approve")
    public ResponseEntity<LeaveResponseDTO> approveLeave(
            @PathVariable Long id) {

        LeaveResponseDTO response =
                leaveService.approveLeave(id, "MANAGER");

        return ResponseEntity.ok(response);
    }

    // Reject leave
    @PutMapping("/{id}/reject")
    public ResponseEntity<LeaveResponseDTO> rejectLeave(
            @PathVariable Long id,
            @Valid @RequestBody LeaveReviewDTO dto) {

        LeaveResponseDTO response =
                leaveService.rejectLeave(
                        id,
                        "MANAGER",
                        dto.getRejectionReason()
                );

        return ResponseEntity.ok(response);
    }

    // Employee leave history
    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<LeaveResponseDTO>> getEmployeeLeaveHistory(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                leaveService.getEmployeeLeaveHistory(employeeId)
        );
    }

    // Employee leave balance
    @GetMapping("/employee/{employeeId}/balance")
    public ResponseEntity<List<LeaveBalanceResponseDTO>> getEmployeeLeaveBalances(
            @PathVariable Long employeeId) {

        return ResponseEntity.ok(
                leaveService.getEmployeeLeaveBalances(employeeId)
        );
    }
    @GetMapping("/pending")
    public ResponseEntity<List<LeaveResponseDTO>> getPendingLeaveRequests() {

        return ResponseEntity.ok(
                leaveService.getPendingLeaveRequests()
        );
    }
}