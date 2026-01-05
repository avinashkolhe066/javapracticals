package com.example;

import com.example.config.AppConfig;
import com.example.entity.Employee;
import com.example.service.EmployeeService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

/**
 * Main Class to Test CRUD Operations
 * Uses Spring's AnnotationConfigApplicationContext for Java-based configuration
 */
public class Main {

    public static void main(String[] args) {

        // Create Spring Application Context using Java Configuration
        AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

        // Get EmployeeService bean
        EmployeeService employeeService = context.getBean(EmployeeService.class);

        System.out.println("\n===== SPRING HIBERNATE CRUD OPERATIONS =====\n");

        // 1. CREATE - Add new employees
        System.out.println("--- CREATE Operation ---");
        Employee emp1 = new Employee("Rahul Kumar", "IT");
        Employee emp2 = new Employee("Priya Sharma", "HR");
        Employee emp3 = new Employee("Amit Singh", "Finance");

        employeeService.createEmployee(emp1);
        employeeService.createEmployee(emp2);
        employeeService.createEmployee(emp3);

        // 2. READ ALL - Display all employees
        System.out.println("\n--- READ ALL Operation ---");
        List<Employee> employees = employeeService.getAllEmployees();
        System.out.println("All Employees:");
        for (Employee emp : employees) {
            System.out.println("  " + emp);
        }

        // 3. READ - Get employee by ID
        System.out.println("\n--- READ by ID Operation ---");
        Employee foundEmployee = employeeService.getEmployee(1);
        if (foundEmployee != null) {
            System.out.println("Employee with ID 1: " + foundEmployee);
        } else {
            System.out.println("Employee with ID 1 not found");
        }

        // 4. UPDATE - Modify an employee
        System.out.println("\n--- UPDATE Operation ---");
        Employee empToUpdate = employeeService.getEmployee(1);
        if (empToUpdate != null) {
            empToUpdate.setName("Rahul Kumar Updated");
            empToUpdate.setDepartment("Development");
            employeeService.updateEmployee(empToUpdate);
        }

        // Display updated employee
        Employee updatedEmployee = employeeService.getEmployee(1);
        System.out.println("Updated Employee: " + updatedEmployee);

        // 5. DELETE - Remove an employee
        System.out.println("\n--- DELETE Operation ---");
        employeeService.deleteEmployee(3);

        // Display remaining employees after deletion
        System.out.println("\n--- Employees after DELETE ---");
        List<Employee> remainingEmployees = employeeService.getAllEmployees();
        for (Employee emp : remainingEmployees) {
            System.out.println("  " + emp);
        }

        System.out.println("\n===== CRUD OPERATIONS COMPLETED =====\n");

        // Close the context
        context.close();
    }
}
