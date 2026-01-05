package com.example.demo.model;

/**
 * Product POJO (Plain Old Java Object) Class
 * 
 * This class represents a Product entity with basic fields.
 * It will be automatically serialized to JSON when returned from REST endpoints.
 */
public class Product {

    // Fields
    private int id;
    private String name;
    private double price;

    /**
     * Default Constructor (Required for JSON deserialization)
     */
    public Product() {
    }

    /**
     * Parameterized Constructor
     * 
     * @param id    - Unique identifier for the product
     * @param name  - Name of the product
     * @param price - Price of the product
     */
    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    /**
     * toString method for debugging purposes
     */
    @Override
    public String toString() {
        return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
    }
}
