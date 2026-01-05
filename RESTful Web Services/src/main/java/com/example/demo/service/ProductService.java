package com.example.demo.service;

import com.example.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Product Service Class
 * 
 * @Service - Marks this class as a Spring Service component.
 *            Spring will automatically create a bean of this class.
 * 
 * This service uses an in-memory ArrayList to store products (no database).
 */
@Service
public class ProductService {

    // In-memory storage for products
    private List<Product> productList = new ArrayList<>();

    // Constructor - Initialize with some sample data
    public ProductService() {
        // Adding some sample products for testing
        productList.add(new Product(1, "Laptop", 75000.00));
        productList.add(new Product(2, "Mobile Phone", 25000.00));
        productList.add(new Product(3, "Headphones", 2500.00));
    }

    /**
     * Get all products
     * 
     * @return List of all products
     */
    public List<Product> getAllProducts() {
        return productList;
    }

    /**
     * Get product by ID
     * 
     * @param id - Product ID to search
     * @return Product if found, null otherwise
     */
    public Product getProductById(int id) {
        for (Product product : productList) {
            if (product.getId() == id) {
                return product;
            }
        }
        return null; // Return null if product not found
    }

    /**
     * Add a new product
     * 
     * @param product - Product object to add
     * @return The added product
     */
    public Product addProduct(Product product) {
        productList.add(product);
        return product;
    }

    /**
     * Update an existing product
     * 
     * @param id      - ID of the product to update
     * @param product - Updated product details
     * @return Updated product if found, null otherwise
     */
    public Product updateProduct(int id, Product product) {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == id) {
                // Update the product at this index
                product.setId(id); // Ensure ID remains the same
                productList.set(i, product);
                return product;
            }
        }
        return null; // Return null if product not found
    }

    /**
     * Delete a product by ID
     * 
     * @param id - ID of the product to delete
     * @return true if deleted successfully, false otherwise
     */
    public boolean deleteProduct(int id) {
        for (int i = 0; i < productList.size(); i++) {
            if (productList.get(i).getId() == id) {
                productList.remove(i);
                return true;
            }
        }
        return false; // Return false if product not found
    }
}
