package com.workforce.workforce_management.Department.controller;

import com.workforce.workforce_management.Department.dto.DepartmentRequestDTO;
import com.workforce.workforce_management.Department.dto.DepartmentResponseDTO;
import com.workforce.workforce_management.Department.service.DepartmentService;

import com.workforce.workforce_management.config.JpaAuditingConfig;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(
        controllers = DepartmentController.class,
        excludeFilters = @ComponentScan.Filter(
                type = FilterType.ASSIGNABLE_TYPE,
                classes = JpaAuditingConfig.class
        )
)
@AutoConfigureMockMvc(addFilters = false)
class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DepartmentService departmentService;
    @Test
    void shouldCreateDepartmentSuccessfully() throws Exception {

        DepartmentResponseDTO response =
                new DepartmentResponseDTO(
                        1L,
                        "Engineering",
                        "Software Development"
                );

        when(departmentService.createDepartment(any(DepartmentRequestDTO.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/departments")
                        .contentType("application/json")
                        .content("""
                            {
                                "name": "Engineering",
                                "description": "Software Development"
                            }
                            """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Engineering"))
                .andExpect(jsonPath("$.description")
                        .value("Software Development"));

        verify(departmentService).createDepartment(
                any(DepartmentRequestDTO.class)
        );
    }
    @Test
    void shouldGetAllDepartmentsSuccessfully() throws Exception {

        DepartmentResponseDTO d1 =
                new DepartmentResponseDTO(
                        1L, "Engineering", "Software Development"
                );

        DepartmentResponseDTO d2 =
                new DepartmentResponseDTO(
                        2L, "HR", "Human Resources"
                );

        when(departmentService.getAllDepartments())
                .thenReturn(List.of(d1, d2));

        mockMvc.perform(get("/api/departments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].name").value("Engineering"))
                .andExpect(jsonPath("$[1].name").value("HR"));

        verify(departmentService).getAllDepartments();
    }
}