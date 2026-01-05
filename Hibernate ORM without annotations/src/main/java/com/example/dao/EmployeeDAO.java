package com.example.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.example.entity.Employee;

/**
 * Employee DAO - Data Access Object
 * Uses Hibernate SessionFactory (injected via Spring XML)
 */
public class EmployeeDAO {
    
    private SessionFactory sessionFactory;
    
    // Setter for dependency injection (configured in applicationContext.xml)
    public void setSessionFactory(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }
    
    /**
     * CREATE - Save a new employee
     */
    public void create(Employee employee) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.save(employee);
            tx.commit();
            System.out.println("Employee created successfully: " + employee);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * READ - Get employee by ID
     */
    public Employee read(int id) {
        Session session = sessionFactory.openSession();
        Employee employee = null;
        try {
            employee = session.get(Employee.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return employee;
    }
    
    /**
     * READ ALL - Get all employees
     */
    @SuppressWarnings("unchecked")
    public List<Employee> readAll() {
        Session session = sessionFactory.openSession();
        List<Employee> employees = null;
        try {
            employees = session.createQuery("FROM Employee").list();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
        return employees;
    }
    
    /**
     * UPDATE - Update an existing employee
     */
    public void update(Employee employee) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            session.update(employee);
            tx.commit();
            System.out.println("Employee updated successfully: " + employee);
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
    
    /**
     * DELETE - Delete an employee by ID
     */
    public void delete(int id) {
        Session session = sessionFactory.openSession();
        Transaction tx = null;
        try {
            tx = session.beginTransaction();
            Employee employee = session.get(Employee.class, id);
            if (employee != null) {
                session.delete(employee);
                System.out.println("Employee deleted successfully: " + employee);
            } else {
                System.out.println("Employee with ID " + id + " not found!");
            }
            tx.commit();
        } catch (Exception e) {
            if (tx != null) tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
