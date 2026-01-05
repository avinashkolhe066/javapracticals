package com.example.entity;

/**
 * Employee Entity - Simple POJO (No Annotations)
 * Mapped using Hibernate XML mapping file
 */
public class Employee {
    
    private int id;
    private String name;
    private String department;
    
    // Default constructor (required by Hibernate)
    public Employee() {
    }
    
    // Parameterized constructor
    public Employee(String name, String department) {
        this.name = name;
        this.department = department;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", department=" + department + "]";
    }
}
