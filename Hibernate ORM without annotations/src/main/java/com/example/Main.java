package com.example;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.entity.Employee;
import com.example.service.EmployeeService;

/**
 * Main Class - Test CRUD Operations
 * Demonstrates Spring + Hibernate without annotations
 */
public class Main {
    
    public static void main(String[] args) {
        
        // Load Spring Application Context from XML configuration
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // Get EmployeeService bean from Spring container
        EmployeeService employeeService = (EmployeeService) context.getBean("employeeService");
        
        System.out.println("========================================");
        System.out.println("Spring + Hibernate CRUD Demo (XML Config)");
        System.out.println("========================================\n");
        
        // -------------------- CREATE --------------------
        System.out.println(">>> CREATE Operation <<<");
        Employee emp1 = new Employee("John Doe", "IT");
        Employee emp2 = new Employee("Jane Smith", "HR");
        Employee emp3 = new Employee("Bob Wilson", "Finance");
        
        employeeService.createEmployee(emp1);
        employeeService.createEmployee(emp2);
        employeeService.createEmployee(emp3);
        System.out.println();
        
        // -------------------- READ ALL --------------------
        System.out.println(">>> READ ALL Operation <<<");
        List<Employee> employees = employeeService.getAllEmployees();
        System.out.println("All Employees:");
        for (Employee emp : employees) {
            System.out.println("  " + emp);
        }
        System.out.println();
        
        // -------------------- READ BY ID --------------------
        System.out.println(">>> READ BY ID Operation <<<");
        Employee fetchedEmployee = employeeService.getEmployeeById(1);
        if (fetchedEmployee != null) {
            System.out.println("Employee with ID 1: " + fetchedEmployee);
        } else {
            System.out.println("Employee with ID 1 not found!");
        }
        System.out.println();
        
        // -------------------- UPDATE --------------------
        System.out.println(">>> UPDATE Operation <<<");
        if (fetchedEmployee != null) {
            fetchedEmployee.setName("John Updated");
            fetchedEmployee.setDepartment("Management");
            employeeService.updateEmployee(fetchedEmployee);
        }
        System.out.println();
        
        // Verify update
        System.out.println(">>> READ AFTER UPDATE <<<");
        Employee updatedEmployee = employeeService.getEmployeeById(1);
        System.out.println("Updated Employee: " + updatedEmployee);
        System.out.println();
        
        // -------------------- DELETE --------------------
        System.out.println(">>> DELETE Operation <<<");
        employeeService.deleteEmployee(2);
        System.out.println();
        
        // Final list
        System.out.println(">>> FINAL LIST <<<");
        List<Employee> finalList = employeeService.getAllEmployees();
        System.out.println("Remaining Employees:");
        for (Employee emp : finalList) {
            System.out.println("  " + emp);
        }
        
        System.out.println("\n========================================");
        System.out.println("CRUD Operations Completed Successfully!");
        System.out.println("========================================");
        
        // Close the context
        ((ClassPathXmlApplicationContext) context).close();
    }
}
