package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application Class
 * 
 * @SpringBootApplication is a convenience annotation that combines:
 * - @Configuration: Tags the class as a source of bean definitions
 * - @EnableAutoConfiguration: Enables Spring Boot's auto-configuration
 * - @ComponentScan: Scans for components in the current package and sub-packages
 */
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        // Starts the Spring Boot application
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("Spring Boot Application Started Successfully!");
    }
}
