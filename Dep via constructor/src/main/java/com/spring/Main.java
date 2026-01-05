package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Main class to demonstrate Constructor-based Dependency Injection
 * using XML configuration (applicationContext.xml)
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Avinash Datta Kolhe Roll No: 77");
        
        // Load Spring XML configuration
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // Get the Employee bean - Spring injects values via constructor
        Employee employee = (Employee) context.getBean("employeeBean");
        
        // Display employee details
        employee.display();
        
        // Close context
        ((ClassPathXmlApplicationContext) context).close();
    }
}
