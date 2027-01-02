package com.workforce.workforce_management.leave.dto;

import com.workforce.workforce_management.leave.enums.LeaveType;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LeaveBalanceResponseDTO {

    private Long id;
    private Long employeeId;
    private LeaveType leaveType;
    private Integer totalDays;
    private Integer usedDays;
    private Integer remainingDays;

    public LeaveBalanceResponseDTO() {
    }

    public LeaveBalanceResponseDTO(
            Long id,
            Long employeeId,
            LeaveType leaveType,
            Integer totalDays,
            Integer usedDays,
            Integer remainingDays
    ) {
        this.id = id;
        this.employeeId = employeeId;
        this.leaveType = leaveType;
        this.totalDays = totalDays;
        this.usedDays = usedDays;
        this.remainingDays = remainingDays;
    }
}