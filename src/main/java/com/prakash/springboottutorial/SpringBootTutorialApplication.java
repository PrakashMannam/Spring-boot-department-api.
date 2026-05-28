package com.prakash.springboottutorial;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Main class that starts the whole Spring Boot application.
@SpringBootApplication
public class SpringBootTutorialApplication {

	public static void main(String[] args) {
		// Bootstraps Spring, starts Tomcat, and creates all Spring-managed beans.
		SpringApplication.run(SpringBootTutorialApplication.class, args);
	}

}
