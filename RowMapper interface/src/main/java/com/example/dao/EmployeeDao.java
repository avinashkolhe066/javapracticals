package com.example.dao;

import java.util.List;

import com.example.model.Employee;

/**
 * EmployeeDao Interface
 * Defines data access operations for Employee entity
 */
public interface EmployeeDao {
    
    /**
     * Fetches all employees from the database
     * @return List of all employees
     */
    List<Employee> getAllEmployees();
    
    /**
     * Fetches an employee by ID
     * @param id - Employee ID
     * @return Employee object if found, null otherwise
     */
    Employee getEmployeeById(int id);
    
    /**
     * Fetches employees by department
     * @param department - Department name
     * @return List of employees in the specified department
     */
    List<Employee> getEmployeesByDepartment(String department);
}
