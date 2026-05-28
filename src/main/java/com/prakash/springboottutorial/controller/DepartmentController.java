package com.prakash.springboottutorial.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.prakash.springboottutorial.entity.Department;
import com.prakash.springboottutorial.error.DepartmentNotFoundException;
import com.prakash.springboottutorial.service.DepartmentService;

import jakarta.validation.Valid;

// Controller that handles all HTTP requests related to departments.
@RestController
public class DepartmentController {

  // Spring injects the service object here so the controller can use business
  // logic.
  @Autowired
  private DepartmentService departmentService;

  // Logger helps us print useful messages in the console while requests are
  // handled.
  private static final Logger LOGGER = LoggerFactory.getLogger(DepartmentController.class);

  // Creates a new department from the JSON request body.
  @PostMapping("/departments")
  public Department saveDepartment(@Valid @RequestBody Department department) {

    LOGGER.info("Inside saveDepartment of DepartmentController");
    return departmentService.saveDepartment(department);
  }

  // Returns the full list of departments from the database.
  @GetMapping("/departments")
  public List<Department> fetchDepartmentsList() {

    LOGGER.info("Inside fetchDepartmentsList of DepartmentController");
    return departmentService.fetchDepartmentsList();
  }

  // Returns one department by using the id from the URL.
  @GetMapping("/departments/{id}")
  public Department fetchDepartmentById(@PathVariable("id") Long departmentId) throws DepartmentNotFoundException {
    return departmentService.fetchDepartmentById(departmentId);
  }

  // Deletes the department whose id comes from the URL.
  @DeleteMapping("/departments/{id}")
  public String deleteDepartmentById(@PathVariable("id") Long departmentId) throws DepartmentNotFoundException {
    departmentService.deleteDepartMentById(departmentId);
    return "Department Deleted Successfully!!";
  }

  // Updates an existing department using new values from the request body.
  @PutMapping("/departments/{id}")
  public Department updateDepartment(@PathVariable("id") Long departmentId, @RequestBody Department department)
      throws DepartmentNotFoundException {
    return departmentService.updateDepartment(departmentId, department);
  }

  // Finds a department by name using the value from the URL.
  @GetMapping("/departments/name/{name}")
  public Department fetchDepartmentByName(@PathVariable("name") String departmentName)
      throws DepartmentNotFoundException {
    return departmentService.findByDepartmentName(departmentName);
  }
}
