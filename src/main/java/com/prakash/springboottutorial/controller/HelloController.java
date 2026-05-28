package com.prakash.springboottutorial.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// Simple controller used to test whether the application is running.
@RestController
public class HelloController {
  

  @Value("${welcome.message}")
  private String welcomeMessage;

  // Handles GET request to the root URL.
  @GetMapping("/")
  public String helloWorld(){
    return welcomeMessage;
  }
}
