
package com.workforce.workforce_management.employee.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeUpdateRequestDTO {

    private String firstName;
    private String lastName;
    private String phone;
    @NotNull(message = "Version is required")
    private Long version;

    public EmployeeUpdateRequestDTO() {
    }


}
