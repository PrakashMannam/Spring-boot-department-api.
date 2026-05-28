package com.prakash.springboottutorial.entity;

import org.springframework.http.HttpStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/*
 * Simple object used for custom error responses.
 *
 * Instead of returning only plain text, we return a structured object like:
 * {
 *   "status": "NOT_FOUND",
 *   "message": "Department not available"
 * }
 *
 * Spring converts this Java object into JSON automatically.
 */
@Data //Lombok gives getters/setters automatically
@NoArgsConstructor
@AllArgsConstructor
public class ErrorMessage {

  // HTTP status to send, for example 404 NOT_FOUND.
  private HttpStatus status;

  // Error message that explains what went wrong.
  private String message;
}
