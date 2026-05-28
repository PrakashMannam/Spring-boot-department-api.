package com.prakash.springboottutorial.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.prakash.springboottutorial.entity.Department;

/*
 * Repository layer for Department.
 *
 * This is the database access layer.
 * We do not write the implementation ourselves.
 *
 * JPA helps map:
 * - Java object -> database table
 * - database row -> Java object
 *
 * Hibernate does the real work underneath.
 * Spring Data JPA makes it easier by giving ready-made methods.
 *
 * JpaRepository<Department, Long> means:
 * - Department = entity this repository works with
 * - Long = type of the primary key
 *
 * Because of JpaRepository, we automatically get methods like:
 * - save()
 * - findAll()
 * - findById()
 * - deleteById()
 *
 * So we do not need to write basic SQL or JDBC code for normal CRUD.
 */
@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

  /*
   * Custom finder method.
   * Spring reads this name and creates the query for us.
   * It means: find department where departmentName matches.
   */
  Optional<Department> findByDepartmentName(String departmentName);

  /*
   * Same as above, but ignores upper/lower case while matching the name.
   * Method names matter here because Spring uses the name to understand
   * what query to create.
   */
  Optional<Department> findByDepartmentNameIgnoreCase(String departmentName);
}
