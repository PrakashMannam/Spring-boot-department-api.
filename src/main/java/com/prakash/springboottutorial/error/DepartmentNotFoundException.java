package com.prakash.springboottutorial.error;

/*
 * Custom exception for the "department not found" case.
 *
 * We throw this when the requested department id does not exist in the database.
 * After it is thrown, Spring passes it to the global exception handler class,
 * which turns it into a clean 404 response for the client.
 */
public class DepartmentNotFoundException extends Exception {

  // Empty constructor.
  public DepartmentNotFoundException() {
  }

  // Most commonly used constructor: lets us send our own message.
  public DepartmentNotFoundException(String message) {
    super(message);
  }

  // Used when we want to wrap another exception as the cause.
  public DepartmentNotFoundException(Throwable cause) {
    super(cause);
  }

  // Used when we want both a custom message and the original cause.
  public DepartmentNotFoundException(String message, Throwable cause) {
    super(message, cause);
  }

  // Full constructor with advanced exception options.
  public DepartmentNotFoundException(String message, Throwable cause, boolean enableSuppression,
      boolean writableStackTrace) {
    super(message, cause, enableSuppression, writableStackTrace);
  }

}
