package com.example.dao;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;

import com.example.mapper.EmployeeRowMapper;
import com.example.model.Employee;

/**
 * EmployeeDaoImpl Class
 * Implements EmployeeDao interface using JdbcTemplate and RowMapper
 */
public class EmployeeDaoImpl implements EmployeeDao {
    
    private JdbcTemplate jdbcTemplate;

    // Setter for dependency injection
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    /**
     * Fetches all employees from the database using RowMapper
     * The query() method executes the SQL and uses RowMapper to convert each row
     */
    @Override
    public List<Employee> getAllEmployees() {
        String sql = "SELECT * FROM employee";
        return jdbcTemplate.query(sql, new EmployeeRowMapper());
    }

    /**
     * Fetches an employee by ID using RowMapper
     * The queryForObject() method returns a single object
     */
    @Override
    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        return jdbcTemplate.queryForObject(sql, new EmployeeRowMapper(), id);
    }

    /**
     * Fetches employees by department using RowMapper
     */
    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        String sql = "SELECT * FROM employee WHERE department = ?";
        return jdbcTemplate.query(sql, new EmployeeRowMapper(), department);
    }
}
