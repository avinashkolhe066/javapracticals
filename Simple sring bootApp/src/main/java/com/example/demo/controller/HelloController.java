package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for handling HTTP requests
 * 
 * @RestController is a convenience annotation that combines:
 * - @Controller: Marks this class as a Spring MVC controller
 * - @ResponseBody: Indicates that return values should be written to the response body
 */
@RestController
public class HelloController {

    /**
     * Handles GET requests to the root URL "/"
     * 
     * @return A simple welcome message
     */
    @GetMapping("/")
    public String hello() {
        return "Spring Boot Application Running Successfully!";
    }
}
