package com.workforce.workforce_management.Department;

import com.workforce.workforce_management.Department.Entity.Department;
import com.workforce.workforce_management.Department.repository.DepartmentRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.springframework.http.MediaType;
@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
class DepartmentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DepartmentRepository departmentRepository;
    @Test
    void shouldCreateDepartmentAndSaveToDatabase() throws Exception {

        String requestJson = """
            {
                "name": "Engineering",
                "description": "Software Development"
            }
            """;

        mockMvc.perform(post("/api/departments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))

                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Engineering"))
                .andExpect(jsonPath("$.description")
                        .value("Software Development"));

        // Verify actual database persistence
        assertEquals(1, departmentRepository.count());

        var savedDepartment = departmentRepository.findAll()
                .get(0);

        assertEquals("Engineering", savedDepartment.getName());
        assertEquals(
                "Software Development",
                savedDepartment.getDescription()
        );
    }
    @Test
    void shouldGetAllDepartmentsFromDatabase() throws Exception {

        // Arrange: Insert department into actual database
        Department department = new Department();
        department.setName("Engineering");
        department.setDescription("Software Development");

        departmentRepository.save(department);

        // Act and Assert: Retrieve through real API
        mockMvc.perform(get("/api/departments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].name").value("Engineering"))
                .andExpect(jsonPath("$[0].description")
                        .value("Software Development"));
    }
    @BeforeEach
    void cleanDatabase() {
        departmentRepository.deleteAll();
    }
    @Test
    void shouldRejectDuplicateDepartment() throws Exception {

        // Arrange: Create the first department
        Department department = new Department();
        department.setName("Engineering");
        department.setDescription("Software Development");

        departmentRepository.save(department);

        String requestJson = """
            {
                "name": "Engineering",
                "description": "Another Engineering Department"
            }
            """;

        // Act and Assert: Attempt to create duplicate
        mockMvc.perform(post("/api/departments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))

                .andExpect(status().isConflict());

        // Verify only one department exists
        assertEquals(1, departmentRepository.count());
    }

}