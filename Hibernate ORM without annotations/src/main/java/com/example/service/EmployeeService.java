package com.example.service;

import java.util.List;

import com.example.dao.EmployeeDAO;
import com.example.entity.Employee;

/**
 * Employee Service - Business Layer
 * Uses Setter-based Dependency Injection (configured in applicationContext.xml)
 */
public class EmployeeService {
    
    private EmployeeDAO employeeDAO;
    
    // Setter for dependency injection (configured in applicationContext.xml)
    public void setEmployeeDAO(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }
    
    /**
     * Create a new employee
     */
    public void createEmployee(Employee employee) {
        employeeDAO.create(employee);
    }
    
    /**
     * Get employee by ID
     */
    public Employee getEmployeeById(int id) {
        return employeeDAO.read(id);
    }
    
    /**
     * Get all employees
     */
    public List<Employee> getAllEmployees() {
        return employeeDAO.readAll();
    }
    
    /**
     * Update an employee
     */
    public void updateEmployee(Employee employee) {
        employeeDAO.update(employee);
    }
    
    /**
     * Delete an employee by ID
     */
    public void deleteEmployee(int id) {
        employeeDAO.delete(id);
    }
}
