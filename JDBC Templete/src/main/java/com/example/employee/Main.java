package com.example.employee;

import com.example.employee.dao.EmployeeDaoImpl;
import com.example.employee.model.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Arrays;
import java.util.List;

/**
 * Main Application Class
 * Demonstrates PreparedStatement operations using Spring JdbcTemplate
 */
public class Main {
    
    public static void main(String[] args) {
        // Load Spring Application Context
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        
        // Get EmployeeDao bean
        EmployeeDaoImpl employeeDao = (EmployeeDaoImpl) context.getBean("employeeDao");
        
        System.out.println("=".repeat(60));
        System.out.println("  Spring JdbcTemplate - PreparedStatement Demo");
        System.out.println("  Employee Application");
        System.out.println("=".repeat(60));
        
        // 1. INSERT Operation using PreparedStatementSetter
        System.out.println("\n--- INSERT Operation (PreparedStatementSetter) ---");
        Employee emp1 = new Employee("John Doe", "IT", 75000.00, "john.doe@company.com");
        Employee emp2 = new Employee("Jane Smith", "HR", 65000.00, "jane.smith@company.com");
        Employee emp3 = new Employee("Mike Johnson", "IT", 80000.00, "mike.j@company.com");
        Employee emp4 = new Employee("Sarah Wilson", "Finance", 70000.00, "sarah.w@company.com");
        
        int result1 = employeeDao.insertEmployee(emp1);
        int result2 = employeeDao.insertEmployee(emp2);
        int result3 = employeeDao.insertEmployee(emp3);
        int result4 = employeeDao.insertEmployee(emp4);
        
        System.out.println("Inserted " + (result1 + result2 + result3 + result4) + " employees");
        
        // 2. INSERT with Generated Key using PreparedStatementCreator
        System.out.println("\n--- INSERT with Generated Key (PreparedStatementCreator) ---");
        Employee emp5 = new Employee("Alex Brown", "Marketing", 72000.00, "alex.b@company.com");
        int generatedId = employeeDao.insertEmployeeWithGeneratedKey(emp5);
        System.out.println("Inserted employee with generated ID: " + generatedId);
        
        // 3. SELECT All Employees
        System.out.println("\n--- SELECT All Employees ---");
        List<Employee> allEmployees = employeeDao.getAllEmployees();
        for (Employee emp : allEmployees) {
            System.out.println(emp);
        }
        
        // 4. SELECT by ID (using varargs internally creates PreparedStatement)
        System.out.println("\n--- SELECT Employee by ID ---");
        Employee foundEmployee = employeeDao.getEmployeeById(1);
        if (foundEmployee != null) {
            System.out.println("Found: " + foundEmployee);
        } else {
            System.out.println("Employee not found");
        }
        
        // 5. SELECT by Department using PreparedStatementSetter
        System.out.println("\n--- SELECT Employees by Department (PreparedStatementSetter) ---");
        List<Employee> itEmployees = employeeDao.getEmployeesByDepartment("IT");
        System.out.println("IT Department Employees:");
        for (Employee emp : itEmployees) {
            System.out.println("  " + emp);
        }
        
        // 6. UPDATE Operation
        System.out.println("\n--- UPDATE Operation ---");
        if (foundEmployee != null) {
            foundEmployee.setSalary(85000.00);
            foundEmployee.setDepartment("Senior IT");
            int updateResult = employeeDao.updateEmployee(foundEmployee);
            System.out.println("Updated " + updateResult + " employee(s)");
            
            // Verify update
            Employee updatedEmp = employeeDao.getEmployeeById(1);
            System.out.println("After Update: " + updatedEmp);
        }
        
        // 7. UPDATE Salary using PreparedStatementSetter
        System.out.println("\n--- UPDATE Salary (PreparedStatementSetter) ---");
        int salaryUpdateResult = employeeDao.updateEmployeeSalary(2, 70000.00);
        System.out.println("Salary updated for " + salaryUpdateResult + " employee(s)");
        Employee afterSalaryUpdate = employeeDao.getEmployeeById(2);
        System.out.println("After Salary Update: " + afterSalaryUpdate);
        
        // 8. COUNT Employees
        System.out.println("\n--- COUNT Employees ---");
        int count = employeeDao.getEmployeeCount();
        System.out.println("Total employees in database: " + count);
        
        // 9. BATCH INSERT using BatchPreparedStatementSetter
        System.out.println("\n--- BATCH INSERT (BatchPreparedStatementSetter) ---");
        List<Employee> batchEmployees = Arrays.asList(
            new Employee("Tom Harris", "Sales", 68000.00, "tom.h@company.com"),
            new Employee("Lisa Davis", "IT", 77000.00, "lisa.d@company.com"),
            new Employee("Chris Lee", "HR", 62000.00, "chris.l@company.com")
        );
        int[] batchResults = employeeDao.batchInsertEmployees(batchEmployees);
        System.out.println("Batch inserted " + batchResults.length + " employees");
        System.out.println("Batch results: " + Arrays.toString(batchResults));
        
        // 10. Verify all employees after batch insert
        System.out.println("\n--- All Employees After Batch Insert ---");
        allEmployees = employeeDao.getAllEmployees();
        for (Employee emp : allEmployees) {
            System.out.println(emp);
        }
        
        // 11. DELETE Operation
        System.out.println("\n--- DELETE Operation ---");
        int deleteResult = employeeDao.deleteEmployee(generatedId);
        System.out.println("Deleted " + deleteResult + " employee(s) with ID: " + generatedId);
        
        // 12. Final Count
        System.out.println("\n--- Final Employee Count ---");
        count = employeeDao.getEmployeeCount();
        System.out.println("Total employees remaining: " + count);
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("  Demo Completed Successfully!");
        System.out.println("=".repeat(60));
        
        // Close context
        ((ClassPathXmlApplicationContext) context).close();
    }
}
