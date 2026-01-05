package com.example;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.example.dao.EmployeeDao;
import com.example.model.Employee;

/**
 * EmployeeApplication - Main Class
 * Demonstrates the use of RowMapper interface to fetch records from database
 * 
 * RowMapper Interface:
 * - Used to map rows of a ResultSet to Java objects
 * - The mapRow() method is called for each row in the ResultSet
 * - Returns a user-defined object for each row
 * - Simplifies the code by separating mapping logic from DAO methods
 */
public class EmployeeApplication {

    public static void main(String[] args) {
        
        // Load Spring Application Context
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // Get EmployeeDao bean
        EmployeeDao employeeDao = (EmployeeDao) context.getBean("employeeDao");
        
        System.out.println("========================================");
        System.out.println("  RowMapper Interface Demonstration");
        System.out.println("  Employee Application");
        System.out.println("========================================\n");
        
        // 1. Fetch all employees using RowMapper
        System.out.println("1. Fetching ALL Employees:");
        System.out.println("----------------------------");
        List<Employee> allEmployees = employeeDao.getAllEmployees();
        for (Employee emp : allEmployees) {
            System.out.println(emp);
        }
        
        // 2. Fetch employee by ID using RowMapper
        System.out.println("\n2. Fetching Employee by ID (103):");
        System.out.println("-----------------------------------");
        Employee employee = employeeDao.getEmployeeById(103);
        System.out.println(employee);
        
        // 3. Fetch employees by department using RowMapper
        System.out.println("\n3. Fetching Employees by Department (IT):");
        System.out.println("--------------------------------------------");
        List<Employee> itEmployees = employeeDao.getEmployeesByDepartment("IT");
        for (Employee emp : itEmployees) {
            System.out.println(emp);
        }
        
        System.out.println("\n========================================");
        System.out.println("  RowMapper Demo Completed Successfully!");
        System.out.println("========================================");
        
        // Close the context
        ((ClassPathXmlApplicationContext) context).close();
    }
}
