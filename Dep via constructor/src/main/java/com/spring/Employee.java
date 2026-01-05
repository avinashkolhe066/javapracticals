package com.spring;

/**
 * Employee class demonstrating Constructor-based Dependency Injection
 * Properties are injected via constructor arguments defined in applicationContext.xml
 */
public class Employee {
    private int id;
    private String name;
    private double salary;

    // Constructor for Dependency Injection
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    // Display method
    public void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
    }
}
