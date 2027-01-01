
package com.workforce.workforce_management.employee.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeSummaryDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;

    public EmployeeSummaryDTO(
            Long id,
            String firstName,
            String lastName,
            String email) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }
}
