
package com.workforce.workforce_management.employee.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmployeeResponseDTO {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private boolean active;
    private Long departmentId;
    private String departmentName;

    public EmployeeResponseDTO() {
    }

    public EmployeeResponseDTO(
            Long id,
            String firstName,
            String lastName,
            String email,
            String phone,
            boolean active,
            Long departmentId,
            String departmentName) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.active = active;
        this.departmentId = departmentId;
        this.departmentName = departmentName;
    }
}
