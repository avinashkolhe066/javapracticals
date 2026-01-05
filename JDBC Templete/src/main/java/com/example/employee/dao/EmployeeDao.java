package com.example.employee.dao;

import com.example.employee.model.Employee;
import java.util.List;

/**
 * Employee DAO Interface
 * Defines CRUD operations for Employee entity
 */
public interface EmployeeDao {
    
    // Create operation
    int insertEmployee(Employee employee);
    
    // Read operations
    Employee getEmployeeById(int id);
    List<Employee> getAllEmployees();
    List<Employee> getEmployeesByDepartment(String department);
    
    // Update operation
    int updateEmployee(Employee employee);
    
    // Delete operation
    int deleteEmployee(int id);
    
    // Count employees
    int getEmployeeCount();
}
