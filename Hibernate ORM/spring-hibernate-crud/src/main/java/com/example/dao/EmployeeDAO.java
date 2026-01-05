package com.example.dao;

import com.example.entity.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Employee DAO (Data Access Object) Class
 * Handles all database operations using Hibernate SessionFactory
 */
@Repository
public class EmployeeDAO {

    @Autowired
    private SessionFactory sessionFactory;

    // CREATE - Save a new employee
    public void create(Employee employee) {
        Session session = sessionFactory.getCurrentSession();
        session.persist(employee);
        System.out.println("Employee created: " + employee);
    }

    // READ - Get employee by ID
    public Employee read(int id) {
        Session session = sessionFactory.getCurrentSession();
        Employee employee = session.get(Employee.class, id);
        return employee;
    }

    // READ ALL - Get all employees
    public List<Employee> readAll() {
        Session session = sessionFactory.getCurrentSession();
        List<Employee> employees = session.createQuery("from Employee", Employee.class).list();
        return employees;
    }

    // UPDATE - Update an existing employee
    public void update(Employee employee) {
        Session session = sessionFactory.getCurrentSession();
        session.merge(employee);
        System.out.println("Employee updated: " + employee);
    }

    // DELETE - Delete an employee by ID
    public void delete(int id) {
        Session session = sessionFactory.getCurrentSession();
        Employee employee = session.get(Employee.class, id);
        if (employee != null) {
            session.remove(employee);
            System.out.println("Employee deleted with id: " + id);
        }
    }
}
