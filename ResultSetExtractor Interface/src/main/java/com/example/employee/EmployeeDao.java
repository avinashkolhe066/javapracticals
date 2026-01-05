package com.example.employee;

import java.util.List;

/**
 * Data Access Object interface for Employee operations.
 */
public interface EmployeeDao {
    
    /**
     * Insert a new employee into the database
     * @param employee the employee to insert
     * @return number of rows affected
     */
    int insertEmployee(Employee employee);
    
    /**
     * Get all employees using ResultSetExtractor
     * @return list of all employees
     */
    List<Employee> getAllEmployees();
    
    /**
     * Get employee by ID using ResultSetExtractor
     * @param id the employee ID
     * @return the employee or null if not found
     */
    Employee getEmployeeById(int id);
    
    /**
     * Get employees by department using ResultSetExtractor
     * @param department the department name
     * @return list of employees in the department
     */
    List<Employee> getEmployeesByDepartment(String department);
    
    /**
     * Get total salary by department using ResultSetExtractor
     * @param department the department name
     * @return total salary of the department
     */
    double getTotalSalaryByDepartment(String department);
    
    /**
     * Update an employee
     * @param employee the employee to update
     * @return number of rows affected
     */
    int updateEmployee(Employee employee);
    
    /**
     * Delete an employee by ID
     * @param id the employee ID
     * @return number of rows affected
     */
    int deleteEmployee(int id);
}
