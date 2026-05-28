package com.prakash.springboottutorial.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import com.prakash.springboottutorial.entity.Department;

@DataJpaTest
public class DepartmentRepositoryTest {

  @Autowired
  private DepartmentRepository departmentRepository;

  @Autowired
  private TestEntityManager entityManager;

  private Department savedDepartment;

  @BeforeEach
  void setUp() {
    Department department = Department.builder()
        .departmentName("Computer Science Engineering")
        .departmentCode("23CSE")
        .departmentAddress("Ongole")
        .build();

    savedDepartment = entityManager.persistAndFlush(department);
  }

  @Test
  public void whenFindById_thenReturnDepartment() {
    @SuppressWarnings("null")
    Department department = departmentRepository.findById(savedDepartment.getDepartmentId()).orElseThrow();
    assertEquals(department.getDepartmentName(), "Computer Science Engineering");
  }

  @Test
  public void whenFindByDepartmentNameIgnoreCase_thenReturnDepartment() {
    Department department = departmentRepository
    .findByDepartmentNameIgnoreCase("computer Science Engineering")
    .orElseThrow();

    assertEquals("23CSE", department.getDepartmentCode());
  }

  @Test
  public void whenDepartmentNotfound_thenReturnEmptyOptional() {
    Optional<Department> department = departmentRepository
    .findByDepartmentNameIgnoreCase("Mechanical");

    assertFalse(department.isPresent());
  }
}

/*
 * THIS test verifies:
 * "Can Spring Data JPA
 * actually fetch correct data
 * from database?"
 */
