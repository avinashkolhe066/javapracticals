package com.example.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.example.model.Employee;

/**
 * EmployeeRowMapper Class
 * Implements RowMapper interface to map each row of ResultSet to Employee object
 * 
 * The RowMapper interface is used to fetch records from the database.
 * It maps each row of the ResultSet to a user-defined object.
 */
public class EmployeeRowMapper implements RowMapper<Employee> {

    /**
     * Maps each row of the ResultSet to an Employee object
     * 
     * @param rs - the ResultSet to map
     * @param rowNum - the number of the current row
     * @return Employee object populated with data from the current row
     * @throws SQLException if a SQLException is encountered
     */
    @Override
    public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
        Employee employee = new Employee();
        employee.setId(rs.getInt("id"));
        employee.setName(rs.getString("name"));
        employee.setDepartment(rs.getString("department"));
        employee.setSalary(rs.getDouble("salary"));
        return employee;
    }
}
