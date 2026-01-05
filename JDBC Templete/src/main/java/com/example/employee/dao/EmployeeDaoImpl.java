package com.example.employee.dao;

import com.example.employee.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;

import java.sql.*;
import java.util.List;

/**
 * Employee DAO Implementation
 * Demonstrates various ways to use PreparedStatement with Spring JdbcTemplate
 */
public class EmployeeDaoImpl implements EmployeeDao {
    
    private JdbcTemplate jdbcTemplate;

    // Setter injection for JdbcTemplate
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper to map ResultSet to Employee object
    private RowMapper<Employee> employeeRowMapper = new RowMapper<Employee>() {
        @Override
        public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
            Employee employee = new Employee();
            employee.setId(rs.getInt("id"));
            employee.setName(rs.getString("name"));
            employee.setDepartment(rs.getString("department"));
            employee.setSalary(rs.getDouble("salary"));
            employee.setEmail(rs.getString("email"));
            return employee;
        }
    };

    /**
     * Insert Employee using PreparedStatementSetter
     * This approach uses a callback interface to set values
     */
    @Override
    public int insertEmployee(Employee employee) {
        String sql = "INSERT INTO employee (name, department, salary, email) VALUES (?, ?, ?, ?)";
        
        // Using PreparedStatementSetter - demonstrates PreparedStatement usage
        return jdbcTemplate.update(sql, new PreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps) throws SQLException {
                ps.setString(1, employee.getName());
                ps.setString(2, employee.getDepartment());
                ps.setDouble(3, employee.getSalary());
                ps.setString(4, employee.getEmail());
            }
        });
    }

    /**
     * Insert Employee using PreparedStatementCreator (returns generated key)
     * This approach gives full control over PreparedStatement creation
     */
    public int insertEmployeeWithGeneratedKey(Employee employee) {
        String sql = "INSERT INTO employee (name, department, salary, email) VALUES (?, ?, ?, ?)";
        
        KeyHolder keyHolder = new GeneratedKeyHolder();
        
        // Using PreparedStatementCreator - full control over statement creation
        jdbcTemplate.update(new PreparedStatementCreator() {
            @Override
            public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
                PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, employee.getName());
                ps.setString(2, employee.getDepartment());
                ps.setDouble(3, employee.getSalary());
                ps.setString(4, employee.getEmail());
                return ps;
            }
        }, keyHolder);
        
        return keyHolder.getKey().intValue();
    }

    /**
     * Get Employee by ID using Object array for parameters
     * Simpler approach for basic queries
     */
    @Override
    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        
        try {
            // Using varargs for parameters - internally uses PreparedStatement
            return jdbcTemplate.queryForObject(sql, employeeRowMapper, id);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Get All Employees
     */
    @Override
    public List<Employee> getAllEmployees() {
        String sql = "SELECT * FROM employee ORDER BY id";
        return jdbcTemplate.query(sql, employeeRowMapper);
    }

    /**
     * Get Employees by Department using PreparedStatementSetter
     */
    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        String sql = "SELECT * FROM employee WHERE department = ?";
        
        // Using PreparedStatementSetter with query
        return jdbcTemplate.query(sql, new PreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps) throws SQLException {
                ps.setString(1, department);
            }
        }, employeeRowMapper);
    }

    /**
     * Update Employee using Object array
     */
    @Override
    public int updateEmployee(Employee employee) {
        String sql = "UPDATE employee SET name = ?, department = ?, salary = ?, email = ? WHERE id = ?";
        
        // Using Object array - internally converted to PreparedStatement
        return jdbcTemplate.update(sql, 
                employee.getName(), 
                employee.getDepartment(), 
                employee.getSalary(), 
                employee.getEmail(),
                employee.getId());
    }

    /**
     * Update Employee Salary using PreparedStatementSetter
     */
    public int updateEmployeeSalary(int id, double newSalary) {
        String sql = "UPDATE employee SET salary = ? WHERE id = ?";
        
        return jdbcTemplate.update(sql, new PreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps) throws SQLException {
                ps.setDouble(1, newSalary);
                ps.setInt(2, id);
            }
        });
    }

    /**
     * Delete Employee by ID
     */
    @Override
    public int deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }

    /**
     * Get Employee Count
     */
    @Override
    public int getEmployeeCount() {
        String sql = "SELECT COUNT(*) FROM employee";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    /**
     * Batch Insert Employees using BatchPreparedStatementSetter
     * Demonstrates batch processing with PreparedStatement
     */
    public int[] batchInsertEmployees(List<Employee> employees) {
        String sql = "INSERT INTO employee (name, department, salary, email) VALUES (?, ?, ?, ?)";
        
        return jdbcTemplate.batchUpdate(sql, new org.springframework.jdbc.core.BatchPreparedStatementSetter() {
            @Override
            public void setValues(PreparedStatement ps, int i) throws SQLException {
                Employee emp = employees.get(i);
                ps.setString(1, emp.getName());
                ps.setString(2, emp.getDepartment());
                ps.setDouble(3, emp.getSalary());
                ps.setString(4, emp.getEmail());
            }

            @Override
            public int getBatchSize() {
                return employees.size();
            }
        });
    }
}
