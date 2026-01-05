package com.example.demo.controller;

import com.example.demo.model.Product;
import com.example.demo.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Product REST Controller
 * 
 * @RestController - Combines @Controller and @ResponseBody.
 *                   All methods return data directly as JSON (not views).
 * 
 * @RequestMapping("/products") - Base URL for all endpoints in this controller.
 */
@RestController
@RequestMapping("/products")
public class ProductController {

    // Inject ProductService using @Autowired
    @Autowired
    private ProductService productService;

    /**
     * GET /products - Get all products
     * 
     * @GetMapping - Maps HTTP GET requests to this method
     * @return List of all products in JSON format
     */
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    /**
     * GET /products/{id} - Get product by ID
     * 
     * @PathVariable - Extracts the 'id' from the URL path
     * @param id - Product ID from URL
     * @return Product object if found, null otherwise
     */
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }

    /**
     * POST /products - Add a new product
     * 
     * @PostMapping - Maps HTTP POST requests to this method
     * @RequestBody - Converts incoming JSON to Product object
     * @param product - Product object from request body
     * @return The added product
     */
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.addProduct(product);
    }

    /**
     * PUT /products/{id} - Update an existing product
     * 
     * @PutMapping - Maps HTTP PUT requests to this method
     * @param id      - Product ID from URL
     * @param product - Updated product details from request body
     * @return Updated product if found
     */
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable int id, @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    /**
     * DELETE /products/{id} - Delete a product
     * 
     * @DeleteMapping - Maps HTTP DELETE requests to this method
     * @param id - Product ID to delete
     * @return Success message
     */
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable int id) {
        boolean deleted = productService.deleteProduct(id);
        if (deleted) {
            return "Product with ID " + id + " deleted successfully!";
        } else {
            return "Product with ID " + id + " not found!";
        }
    }
}
