package com.prakash.springboottutorial.service;

import java.util.List;
import com.prakash.springboottutorial.entity.Department;
import com.prakash.springboottutorial.error.DepartmentNotFoundException;

// Service interface that defines the operations available for departments.
public interface DepartmentService {

  // Saves a new department into the database.
  public Department saveDepartment(Department department);

  // Returns all departments.
  public List<Department> fetchDepartmentsList();

  

  // Returns one department by id, or throws an exception if it does not exist.
  public Department fetchDepartmentById(Long departmentId) throws DepartmentNotFoundException;

  // Deletes a department by id.
  public void deleteDepartMentById(Long departmentId) throws DepartmentNotFoundException;

  // Updates an existing department.
  public Department updateDepartment(Long departmentId, Department department) throws DepartmentNotFoundException;

  // Finds a department by name.
  public Department findByDepartmentName(String dep) throws DepartmentNotFoundException;
  
}
