package com.prakash.springboottutorial.service;

import java.util.List;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.prakash.springboottutorial.entity.Department;
import com.prakash.springboottutorial.error.DepartmentNotFoundException;
import com.prakash.springboottutorial.repository.DepartmentRepository;

// Service implementation that contains the actual department business logic.
@Service
public class DepartmentServiceImpl implements DepartmentService {

  // Keep one common message so API responses and tests stay consistent.
  private static final String DEPARTMENT_NOT_FOUND_MESSAGE = "Department not available";

  // Spring injects the repository so this service can talk to the database.

  @Autowired
  private DepartmentRepository departmentRepository;

  @Override
  public Department saveDepartment(Department department) {
    // Saves the entity and returns the saved version.
    return departmentRepository.save(department);
  }

  @Override
  public List<Department> fetchDepartmentsList() {
    // Reads all department rows from the database.
    return departmentRepository.findAll();
  }

  @Override
  public Department fetchDepartmentById(Long departmentId) throws DepartmentNotFoundException {
    // Optional is used because the department may or may not exist.

    // If the department is missing, we throw our custom exception.
    return departmentRepository.findById(departmentId)
        .orElseThrow(() -> new DepartmentNotFoundException(DEPARTMENT_NOT_FOUND_MESSAGE));
  }

  @Override
  public void deleteDepartMentById(Long departmentId) throws DepartmentNotFoundException {
    // Deletes the row that matches the given id.
    Department depDB = departmentRepository.findById(departmentId)
        .orElseThrow(() -> new DepartmentNotFoundException(DEPARTMENT_NOT_FOUND_MESSAGE));

    departmentRepository.delete(depDB);
  }

  @Override
  public Department updateDepartment(Long departmentId, Department department) throws DepartmentNotFoundException {
    // First get the existing department from the database.
    Department depDB = departmentRepository.findById(departmentId)
        .orElseThrow(() -> new DepartmentNotFoundException(DEPARTMENT_NOT_FOUND_MESSAGE));

    // Update only if a valid new name is sent.
    if (Objects.nonNull(department.getDepartmentName()) && !"".equalsIgnoreCase(department.getDepartmentName())) {
      depDB.setDepartmentName(department.getDepartmentName());
    }

    // Update only if a valid new code is sent.
    if (Objects.nonNull(department.getDepartmentCode()) && !"".equalsIgnoreCase(department.getDepartmentCode())) {
      depDB.setDepartmentCode(department.getDepartmentCode());
    }

    // Update only if a valid new address is sent.
    if (Objects.nonNull(department.getDepartmentAddress()) && !"".equalsIgnoreCase(department.getDepartmentAddress())) {
      depDB.setDepartmentAddress(department.getDepartmentAddress());
    }

    // Save the updated department back to the database.
    return saveDepartment(depDB);
  }

  @Override
  public Department findByDepartmentName(String departmentName) throws DepartmentNotFoundException {
    // Finds a department by name without caring about upper/lower case.
    return departmentRepository.findByDepartmentNameIgnoreCase(departmentName)
        .orElseThrow(() -> new DepartmentNotFoundException(DEPARTMENT_NOT_FOUND_MESSAGE));
  }
}
