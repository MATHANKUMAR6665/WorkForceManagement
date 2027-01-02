package com.workforce.workforce_management.leave.dto;

import jakarta.validation.constraints.Size;

public class LeaveReviewDTO {

    @Size(max = 500, message = "Rejection reason cannot exceed 500 characters")
    private String rejectionReason;

    public LeaveReviewDTO() {
    }

    public String getRejectionReason() {
        return rejectionReason;
    }

    public void setRejectionReason(String rejectionReason) {
        this.rejectionReason = rejectionReason;
    }
}