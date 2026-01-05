# RESTful Web Services Demo Application

## Project Overview

This is a **Spring Boot RESTful Web Services** application that demonstrates basic CRUD (Create, Read, Update, Delete) operations for managing products. The application uses an **in-memory ArrayList** to store product data (no external database required).

---

## Tech Stack

| Technology | Version |
|------------|---------|
| Java | 17 |
| Spring Boot | 3.2.0 |
| Spring Web (spring-boot-starter-web) | Included |
| Spring Boot DevTools | Included (for hot reload) |
| Build Tool | Maven |
| Packaging | JAR |

---

## Project Structure

```
RESTful Web Services/
├── pom.xml                          # Maven configuration file
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/demo/
│       │       ├── DemoApplication.java          # Main Spring Boot Application
│       │       ├── controller/
│       │       │   └── ProductController.java    # REST Controller
│       │       ├── model/
│       │       │   └── Product.java              # Product POJO class
│       │       └── service/
│       │           └── ProductService.java       # Business Logic Layer
│       └── resources/
│           └── application.properties            # Application configuration
└── target/                          # Compiled output directory
```

### Layer Description

| Layer | Class | Purpose |
|-------|-------|---------|
| Controller | `ProductController.java` | Handles HTTP requests and responses |
| Service | `ProductService.java` | Contains business logic and in-memory data storage |
| Model | `Product.java` | POJO class representing product entity |

---

## Database Setup

**This application does NOT use any external database.**

The application uses an **in-memory ArrayList** in `ProductService.java` to store product data. Data is pre-populated with sample products at startup and will be lost when the application stops.

### Sample Data (Pre-loaded)

| ID | Name | Price |
|----|------|-------|
| 1 | Laptop | 75000.00 |
| 2 | Mobile Phone | 25000.00 |
| 3 | Headphones | 2500.00 |

---

## Model Class

### Product

**Class:** `com.example.demo.model.Product`

| Field | Data Type | Description |
|-------|-----------|-------------|
| `id` | int | Unique identifier for the product (Primary Key) |
| `name` | String | Name of the product |
| `price` | double | Price of the product |

---

## API Endpoints

**Base URL:** `http://localhost:8080/products`

### 1. Get All Products

| Property | Value |
|----------|-------|
| **HTTP Method** | GET |
| **Endpoint** | `/products` |
| **Purpose** | Retrieve all products |

**Response Example:**
```json
[
    {
        "id": 1,
        "name": "Laptop",
        "price": 75000.0
    },
    {
        "id": 2,
        "name": "Mobile Phone",
        "price": 25000.0
    },
    {
        "id": 3,
        "name": "Headphones",
        "price": 2500.0
    }
]
```

---

### 2. Get Product by ID

| Property | Value |
|----------|-------|
| **HTTP Method** | GET |
| **Endpoint** | `/products/{id}` |
| **Purpose** | Retrieve a specific product by ID |

**Example:** `GET /products/1`

**Response Example:**
```json
{
    "id": 1,
    "name": "Laptop",
    "price": 75000.0
}
```

---

### 3. Add New Product

| Property | Value |
|----------|-------|
| **HTTP Method** | POST |
| **Endpoint** | `/products` |
| **Purpose** | Add a new product |

**Request Body (JSON):**
```json
{
    "id": 4,
    "name": "Tablet",
    "price": 35000.00
}
```

**Response:** Returns the added product.

---

### 4. Update Product

| Property | Value |
|----------|-------|
| **HTTP Method** | PUT |
| **Endpoint** | `/products/{id}` |
| **Purpose** | Update an existing product |

**Example:** `PUT /products/1`

**Request Body (JSON):**
```json
{
    "name": "Gaming Laptop",
    "price": 95000.00
}
```

**Response:** Returns the updated product.

---

### 5. Delete Product

| Property | Value |
|----------|-------|
| **HTTP Method** | DELETE |
| **Endpoint** | `/products/{id}` |
| **Purpose** | Delete a product by ID |

**Example:** `DELETE /products/3`

**Response:**
```
Product with ID 3 deleted successfully!
```

---

## API Endpoints Summary Table

| HTTP Method | Endpoint | Purpose |
|-------------|----------|---------|
| GET | `/products` | Get all products |
| GET | `/products/{id}` | Get product by ID |
| POST | `/products` | Add new product |
| PUT | `/products/{id}` | Update product |
| DELETE | `/products/{id}` | Delete product |

---

## How to Run

### Prerequisites

1. **Java 17** or higher installed
2. **Maven** installed (or use the included Maven wrapper if available)
3. **IDE** (IntelliJ IDEA, Eclipse, VS Code) - Optional

### Steps to Run

1. **Open Terminal/Command Prompt** and navigate to the project directory:
   ```bash
   cd "RESTful Web Services"
   ```

2. **Build the project:**
   ```bash
   mvn clean compile
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application:**
   - Open a browser or API testing tool (like Postman)
   - Base URL: `http://localhost:8080/products`

### Server Configuration

| Property | Value |
|----------|-------|
| Server Port | **8080** |
| Application Name | RESTful-Web-Services-Demo |

---

## Testing the API

You can test the API using:

1. **Browser** - For GET requests only
2. **Postman** - For all HTTP methods
3. **cURL** - Command line tool

### cURL Examples

**Get All Products:**
```bash
curl http://localhost:8080/products
```

**Get Product by ID:**
```bash
curl http://localhost:8080/products/1
```

**Add New Product:**
```bash
curl -X POST http://localhost:8080/products -H "Content-Type: application/json" -d "{\"id\":4,\"name\":\"Tablet\",\"price\":35000}"
```

**Update Product:**
```bash
curl -X PUT http://localhost:8080/products/1 -H "Content-Type: application/json" -d "{\"name\":\"Gaming Laptop\",\"price\":95000}"
```

**Delete Product:**
```bash
curl -X DELETE http://localhost:8080/products/3
```

---

## Key Annotations Used

| Annotation | Description |
|------------|-------------|
| `@SpringBootApplication` | Main application class annotation |
| `@RestController` | Marks class as REST controller |
| `@RequestMapping` | Base URL mapping for controller |
| `@GetMapping` | Maps HTTP GET requests |
| `@PostMapping` | Maps HTTP POST requests |
| `@PutMapping` | Maps HTTP PUT requests |
| `@DeleteMapping` | Maps HTTP DELETE requests |
| `@PathVariable` | Extracts value from URL path |
| `@RequestBody` | Converts JSON request body to object |
| `@Autowired` | Dependency injection |
| `@Service` | Marks class as service component |

---

## Author

**College Practical Submission**

---
