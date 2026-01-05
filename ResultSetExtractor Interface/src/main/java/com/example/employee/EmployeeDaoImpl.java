package com.example.employee;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;

/**
 * Implementation of EmployeeDao using Spring JdbcTemplate and ResultSetExtractor.
 * 
 * ResultSetExtractor interface is used to fetch records from the database.
 * It extracts data from ResultSet and returns a single object (can be a list).
 * 
 * Key Points about ResultSetExtractor:
 * 1. It defines only one method: extractData(ResultSet rs)
 * 2. It gives you control over the entire ResultSet
 * 3. You are responsible for iterating through the ResultSet
 * 4. Useful when you need to extract multiple rows into a collection
 * 5. Useful for complex extraction logic (e.g., mapping to nested objects)
 */
public class EmployeeDaoImpl implements EmployeeDao {

    private JdbcTemplate jdbcTemplate;

    // Setter for dependency injection
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public int insertEmployee(Employee employee) {
        String sql = "INSERT INTO employee (id, name, department, salary) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql, employee.getId(), employee.getName(), 
                                   employee.getDepartment(), employee.getSalary());
    }

    /**
     * Demonstrates ResultSetExtractor to fetch all employees.
     * The ResultSetExtractor handles the entire ResultSet at once.
     */
    @Override
    public List<Employee> getAllEmployees() {
        String sql = "SELECT * FROM employee";
        
        // Using ResultSetExtractor with anonymous inner class
        return jdbcTemplate.query(sql, new ResultSetExtractor<List<Employee>>() {
            
            @Override
            public List<Employee> extractData(ResultSet rs) throws SQLException, DataAccessException {
                List<Employee> employees = new ArrayList<>();
                
                // Iterate through the ResultSet manually
                while (rs.next()) {
                    Employee employee = new Employee();
                    employee.setId(rs.getInt("id"));
                    employee.setName(rs.getString("name"));
                    employee.setDepartment(rs.getString("department"));
                    employee.setSalary(rs.getDouble("salary"));
                    employees.add(employee);
                }
                
                return employees;
            }
        });
    }

    /**
     * Demonstrates ResultSetExtractor to fetch a single employee by ID.
     * Returns the first matching employee or null if not found.
     */
    @Override
    public Employee getEmployeeById(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        
        // Using ResultSetExtractor with lambda expression (Java 8+)
        return jdbcTemplate.query(sql, new Object[]{id}, (ResultSet rs) -> {
            if (rs.next()) {
                Employee employee = new Employee();
                employee.setId(rs.getInt("id"));
                employee.setName(rs.getString("name"));
                employee.setDepartment(rs.getString("department"));
                employee.setSalary(rs.getDouble("salary"));
                return employee;
            }
            return null;
        });
    }

    /**
     * Demonstrates ResultSetExtractor to fetch employees by department.
     * Shows filtering data using parameterized queries.
     */
    @Override
    public List<Employee> getEmployeesByDepartment(String department) {
        String sql = "SELECT * FROM employee WHERE department = ?";
        
        // Using ResultSetExtractor with lambda expression
        return jdbcTemplate.query(sql, new Object[]{department}, (ResultSet rs) -> {
            List<Employee> employees = new ArrayList<>();
            
            while (rs.next()) {
                Employee employee = new Employee();
                employee.setId(rs.getInt("id"));
                employee.setName(rs.getString("name"));
                employee.setDepartment(rs.getString("department"));
                employee.setSalary(rs.getDouble("salary"));
                employees.add(employee);
            }
            
            return employees;
        });
    }

    /**
     * Demonstrates ResultSetExtractor to calculate aggregate values.
     * This shows how ResultSetExtractor can be used for computations.
     */
    @Override
    public double getTotalSalaryByDepartment(String department) {
        String sql = "SELECT SUM(salary) as total_salary FROM employee WHERE department = ?";
        
        // Using ResultSetExtractor to extract a single computed value
        return jdbcTemplate.query(sql, new Object[]{department}, (ResultSet rs) -> {
            if (rs.next()) {
                return rs.getDouble("total_salary");
            }
            return 0.0;
        });
    }

    @Override
    public int updateEmployee(Employee employee) {
        String sql = "UPDATE employee SET name = ?, department = ?, salary = ? WHERE id = ?";
        return jdbcTemplate.update(sql, employee.getName(), employee.getDepartment(), 
                                   employee.getSalary(), employee.getId());
    }

    @Override
    public int deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}
