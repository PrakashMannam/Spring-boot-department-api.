package com.prakash.springboottutorial.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.prakash.springboottutorial.entity.Department;
import com.prakash.springboottutorial.service.DepartmentService;

@WebMvcTest
public class DepartmentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private DepartmentService departmentService;

    private Department department;

    @BeforeEach
    void setUp() {
        department = Department.builder()
                .departmentAddress("Ongole")
                .departmentCode("23CSE")
                .departmentName("CSE")
                .departmentId(1L)
                .build();
    }

    @Test // Marks this method as a JUnit test case
    void FetchDepartmentById() throws Exception {

        // Mock behavior setup
        // IF departmentService.fetchDepartmentById(1L) is called,
        // THEN return the fake 'department' object
        Mockito.when(departmentService.fetchDepartmentById(1L))
                .thenReturn(department);

        // Simulate an HTTP GET request to:
        // GET /departments/1
        mockMvc.perform(get("/departments/1")

                // Adds request header:
                // Content-Type: application/json
                .contentType(MediaType.APPLICATION_JSON))

                // Verify that HTTP status code is 200 OK
                .andExpect(status().isOk())

                // Verify JSON response body
                // "$" means root of JSON object
                // "departmentName" means check this field
                .andExpect(jsonPath("$.departmentName")

                        // Verify its value equals:
                        // department.getDepartmentName()
                        // which is "CSE"
                        .value(department.getDepartmentName()));
    }

    @Test
    void SaveDepartment() throws Exception {

        Department inputDepartment = Department.builder()
                .departmentAddress("Ongole")
                .departmentCode("23CSE")
                .departmentName("CSE")
                .build();
        Mockito.when(departmentService.saveDepartment(inputDepartment))
                .thenReturn(inputDepartment);

        mockMvc.perform(post("/departments")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\n" +
                        "\t\"departmentAddress\": \"Ongole\",\n" +
                        "\t\"departmentName\": \"CSE\",\n" +
                        "\t\"departmentCode\": \"23CSE\"\n" +
                        "}"))
                .andExpect(status().isOk());
    }
}
/*
 * mockMvc.perform()
 * ↓
 * DispatcherServlet
 * ↓
 * DepartmentController endpoint matched
 * ↓
 * JSON converted to Department object
 * ↓
 * departmentService.saveDepartment()
 * ↓
 * mock object returns fake response
 * ↓
 * controller returns response
 * ↓
 * MockMvc captures response
 */