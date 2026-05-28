package com.prakash.springboottutorial.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Entity class that represents one department record in the database.
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Department {
  
  // Primary key of the department table. Value is generated automatically.
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long departmentId;

  // Department name is required while creating a department.
  @NotBlank(message = "Please Add Department Name")
  /*@Length(max = 5 , min = 3)
  @Size(max = 10 , min = 0)
  @Email
  @Positive
  @Negative
  @PositiveOrZero
  @NegativeOrZero
  @Future
  @FutureOrPresent
  @PastOrPresent*/
  private String departmentName;

  // Basic extra details stored for each department.
  private String departmentAddress;
  private String departmentCode;
}
