package com.workforce.workforce_management.leave.dto;

import com.workforce.workforce_management.leave.enums.LeaveStatus;
import com.workforce.workforce_management.leave.enums.LeaveType;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter
@Setter
public class LeaveResponseDTO {

    private Long id;
    private Long employeeId;
    private String employeeName;
    private LeaveType leaveType;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer totalDays;
    private String reason;
    private LeaveStatus status;
    private String reviewedBy;
    private LocalDateTime reviewedAt;
    private String rejectionReason;

    public LeaveResponseDTO() {
    }

    public LeaveResponseDTO(
            Long id,
            Long employeeId,
            String employeeName,
            LeaveType leaveType,
            LocalDate startDate,
            LocalDate endDate,
            Integer totalDays,
            String reason,
            LeaveStatus status,
            String reviewedBy,
            LocalDateTime reviewedAt,
            String rejectionReason
    ) {
        this.id = id;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.totalDays = totalDays;
        this.reason = reason;
        this.status = status;
        this.reviewedBy = reviewedBy;
        this.reviewedAt = reviewedAt;
        this.rejectionReason = rejectionReason;
    }

    // Generate getters and setters
}