package com.example.service;

import com.example.dao.EmployeeDAO;
import com.example.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Employee Service Class
 * Business layer that calls DAO methods
 * Uses @Transactional for transaction management
 */
@Service
public class EmployeeService {

    @Autowired
    private EmployeeDAO employeeDAO;

    // CREATE - Save a new employee
    @Transactional
    public void createEmployee(Employee employee) {
        employeeDAO.create(employee);
    }

    // READ - Get employee by ID
    @Transactional(readOnly = true)
    public Employee getEmployee(int id) {
        return employeeDAO.read(id);
    }

    // READ ALL - Get all employees
    @Transactional(readOnly = true)
    public List<Employee> getAllEmployees() {
        return employeeDAO.readAll();
    }

    // UPDATE - Update an existing employee
    @Transactional
    public void updateEmployee(Employee employee) {
        employeeDAO.update(employee);
    }

    // DELETE - Delete an employee by ID
    @Transactional
    public void deleteEmployee(int id) {
        employeeDAO.delete(id);
    }
}
