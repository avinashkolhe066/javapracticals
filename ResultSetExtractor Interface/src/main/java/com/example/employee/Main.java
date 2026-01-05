package com.example.employee;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Main class to demonstrate ResultSetExtractor Interface in Spring JDBC.
 * 
 * ResultSetExtractor is a callback interface used by JdbcTemplate's query methods.
 * It allows you to process the entire ResultSet and return a single result object.
 * 
 * Key Differences from RowMapper:
 * - ResultSetExtractor: You iterate through ResultSet manually, returns single object
 * - RowMapper: Spring iterates for you, maps each row to an object
 * 
 * When to use ResultSetExtractor:
 * 1. When you need to process the entire ResultSet at once
 * 2. When you need to create a complex object from multiple rows
 * 3. When you need to perform aggregations or computations
 * 4. When you need more control over ResultSet iteration
 */
public class Main {

    public static void main(String[] args) {
        
        // Load Spring Application Context
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // Get EmployeeDao bean
        EmployeeDao employeeDao = (EmployeeDao) context.getBean("employeeDao");
        
        System.out.println("=".repeat(60));
        System.out.println("   ResultSetExtractor Interface Demo - Employee Application");
        System.out.println("=".repeat(60));
        
        // 1. Insert sample employees
        System.out.println("\n>>> Inserting Employees...");
        insertSampleEmployees(employeeDao);
        
        // 2. Demonstrate getAllEmployees using ResultSetExtractor
        System.out.println("\n>>> Getting All Employees (using ResultSetExtractor):");
        System.out.println("-".repeat(50));
        List<Employee> allEmployees = employeeDao.getAllEmployees();
        for (Employee emp : allEmployees) {
            System.out.println(emp);
        }
        
        // 3. Demonstrate getEmployeeById using ResultSetExtractor
        System.out.println("\n>>> Getting Employee by ID = 102 (using ResultSetExtractor):");
        System.out.println("-".repeat(50));
        Employee employee = employeeDao.getEmployeeById(102);
        if (employee != null) {
            System.out.println("Found: " + employee);
        } else {
            System.out.println("Employee not found!");
        }
        
        // 4. Demonstrate getEmployeesByDepartment using ResultSetExtractor
        System.out.println("\n>>> Getting Employees by Department = 'IT' (using ResultSetExtractor):");
        System.out.println("-".repeat(50));
        List<Employee> itEmployees = employeeDao.getEmployeesByDepartment("IT");
        for (Employee emp : itEmployees) {
            System.out.println(emp);
        }
        
        // 5. Demonstrate getTotalSalaryByDepartment using ResultSetExtractor
        System.out.println("\n>>> Getting Total Salary by Department (using ResultSetExtractor):");
        System.out.println("-".repeat(50));
        double itSalary = employeeDao.getTotalSalaryByDepartment("IT");
        double hrSalary = employeeDao.getTotalSalaryByDepartment("HR");
        System.out.println("Total Salary in IT Department: $" + itSalary);
        System.out.println("Total Salary in HR Department: $" + hrSalary);
        
        // 6. Demonstrate update operation
        System.out.println("\n>>> Updating Employee ID = 101...");
        System.out.println("-".repeat(50));
        Employee updateEmp = employeeDao.getEmployeeById(101);
        if (updateEmp != null) {
            updateEmp.setSalary(65000.00);
            updateEmp.setDepartment("Management");
            int updated = employeeDao.updateEmployee(updateEmp);
            System.out.println("Rows updated: " + updated);
            System.out.println("Updated Employee: " + employeeDao.getEmployeeById(101));
        }
        
        // 7. Demonstrate delete operation
        System.out.println("\n>>> Deleting Employee ID = 105...");
        System.out.println("-".repeat(50));
        int deleted = employeeDao.deleteEmployee(105);
        System.out.println("Rows deleted: " + deleted);
        
        // 8. Show final list of employees
        System.out.println("\n>>> Final List of Employees:");
        System.out.println("-".repeat(50));
        List<Employee> finalList = employeeDao.getAllEmployees();
        for (Employee emp : finalList) {
            System.out.println(emp);
        }
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("   Demo Completed Successfully!");
        System.out.println("=".repeat(60));
        
        // Close the context
        ((ClassPathXmlApplicationContext) context).close();
    }
    
    /**
     * Helper method to insert sample employees for demonstration
     */
    private static void insertSampleEmployees(EmployeeDao employeeDao) {
        try {
            employeeDao.insertEmployee(new Employee(101, "John Smith", "IT", 55000.00));
            employeeDao.insertEmployee(new Employee(102, "Jane Doe", "HR", 48000.00));
            employeeDao.insertEmployee(new Employee(103, "Bob Johnson", "IT", 62000.00));
            employeeDao.insertEmployee(new Employee(104, "Alice Williams", "HR", 51000.00));
            employeeDao.insertEmployee(new Employee(105, "Charlie Brown", "IT", 58000.00));
            System.out.println("Sample employees inserted successfully!");
        } catch (Exception e) {
            System.out.println("Employees may already exist or error occurred: " + e.getMessage());
        }
    }
}
