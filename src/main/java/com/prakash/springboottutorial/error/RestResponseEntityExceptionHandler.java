package com.prakash.springboottutorial.error;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.prakash.springboottutorial.entity.ErrorMessage;

/*
 * Global exception handler for controller errors.
 *
 * @ControllerAdvice tells Spring:
 * "Use this class when exceptions happen during controller request handling."
 *
 * By extending ResponseEntityExceptionHandler, this class sits on top of
 * Spring's default web exception handling support.
 */
@ControllerAdvice
@ResponseStatus
public class RestResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {

      private final Logger LOGGER = LoggerFactory.getLogger(RestResponseEntityExceptionHandler.class);

      /*
       * This method runs when DepartmentNotFoundException is thrown anywhere
       * in controller flow.
       *
       * ResponseEntity<ErrorMessage> means:
       * - ResponseEntity = full HTTP response object
       * - <ErrorMessage> = the response body type
       */
      @ExceptionHandler(DepartmentNotFoundException.class)
      public ResponseEntity<ErrorMessage> departmentNotFoundException(
                  DepartmentNotFoundException exception,
                  WebRequest request) {

            // WebRequest contains current request information if we ever need it.

            // Create a custom error body using the exception message.
            ErrorMessage message = new ErrorMessage(
                        HttpStatus.NOT_FOUND,
                        exception.getMessage());

            LOGGER.error(
                        "Department exception occured:{}",
                        exception.getMessage());
            // Send HTTP 404 with the custom JSON error body.
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(message);
      }
}

/*
 * Flow:
 *
 * 1. Request reaches DepartmentController
 * 2. Controller calls service
 * 3. Service tries to find the department
 * 4. Department is missing
 * 5. Service throws DepartmentNotFoundException
 * 6. Spring looks for a matching @ExceptionHandler
 * 7. Spring finds this class because of @ControllerAdvice
 * 8. Spring runs departmentNotFoundException(...)
 * 9. ErrorMessage object is created
 * 10. Spring sends HTTP 404 with JSON response
 */
