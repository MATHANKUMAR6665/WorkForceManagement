
package com.workforce.workforce_management.Department.dto;

import java.util.List;

import com.workforce.workforce_management.employee.dto.EmployeeSummaryDTO;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepartmentDetailResponseDTO {

    private Long id;
    private String name;
    private String description;

    private List<EmployeeSummaryDTO> employees;

    public DepartmentDetailResponseDTO(
            Long id,
            String name,
            String description,
            List<EmployeeSummaryDTO> employees) {

        this.id = id;
        this.name = name;
        this.description = description;
        this.employees = employees;
    }
}
