package com.prakash.springboottutorial.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.prakash.springboottutorial.entity.Department;
import com.prakash.springboottutorial.error.DepartmentNotFoundException;
import com.prakash.springboottutorial.repository.DepartmentRepository;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceTest {

  private Department department;

  @InjectMocks
  private DepartmentServiceImpl departmentService;

  @Mock
  private DepartmentRepository departmentRepository;

  @BeforeEach
  void setUp() {
    department = Department.builder()
        .departmentName("CSE")
        .departmentAddress("Ongole")
        .departmentCode("23CSE")
        .departmentId(1L)
        .build();
  }

  @Test
  @DisplayName("Get Data based on valid Department Name")
  public void whenValidDepartmentName_thenDepartmentShouldFound() throws DepartmentNotFoundException {
    String departmentName = "CSE";
    Mockito.when(departmentRepository.findByDepartmentNameIgnoreCase(departmentName))
        .thenReturn(Optional.of(department));

    Department found = departmentService.findByDepartmentName(departmentName);

    assertEquals(departmentName, found.getDepartmentName());
  }

  @Test
  public void whenDepartmentNotFound_throwException() {
    Mockito.when(departmentRepository.findById(1L))
        .thenReturn(Optional.empty());

    DepartmentNotFoundException exception = assertThrows(DepartmentNotFoundException.class,
                                        () ->
                                        departmentService.fetchDepartmentById(1L));
    assertEquals("Department not available", exception.getMessage());
  }
}

/*
 * setUp() runs first
 * ↓
 * department object created
 * ↓
 * Mockito behavior configured
 * ↓
 * test method starts
 * ↓
 * service method called
 * ↓
 * service calls repository
 * ↓
 * Mockito returns prepared department object
 * ↓
 * assertEquals checks result
 */
