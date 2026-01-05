package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application Class
 * 
 * @SpringBootApplication - This annotation combines:
 *   - @Configuration: Marks this class as a source of bean definitions
 *   - @EnableAutoConfiguration: Enables Spring Boot's auto-configuration
 *   - @ComponentScan: Scans for components in the current package and sub-packages
 */
@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        // SpringApplication.run() bootstraps the Spring application
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("RESTful Web Services Application Started Successfully!");
        System.out.println("Access the API at: http://localhost:8080/products");
    }
}
