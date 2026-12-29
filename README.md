
# HCL E-Commerce Backend

## Project Overview

A Spring Boot-based E-commerce backend application for managing products using REST APIs and MySQL. The application also integrates with the external FakeStore API to retrieve product information.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Spring RestClient
- Jakarta Bean Validation
- IntelliJ IDEA
- Git and GitHub

## Features

- Create new products
- Retrieve all products
- Retrieve products by ID
- Update existing products
- Partially update products
- Delete products
- External FakeStore API integration
- Input validation
- Global exception handling
- Pagination
- Environment variable-based database password configuration

## REST API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /products | Retrieve all products |
| GET | /products/{id} | Retrieve product by ID |
| POST | /products | Create a product |
| PUT | /products/{id} | Update a product |
| PATCH | /products/{id} | Partially update a product |
| DELETE | /products/{id} | Delete a product |
| GET | /products?page=0&size=2 | Retrieve paginated products |
| GET | /fakestore/products | Retrieve external products |
| GET | /fakestore/products/{id} | Retrieve external product by ID |

## Sample Product JSON

```json
{
  "name": "HP Laptop",
  "qty": 10,
  "price": 60000
}
```

## HTTP Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 OK | Successful request |
| 201 Created | Product created successfully |
| 204 No Content | Product deleted successfully |
| 400 Bad Request | Invalid input |
| 404 Not Found | Product not found |

## Project Structure

```text
src/main/java/com/hcl/Nainey/
├── controller/
│   ├── ProductController.java
│   └── FakeStoreController.java
├── exception/
│   ├── GlobalExceptionHandler.java
│   └── ProductNotFoundException.java
├── model/
│   └── Product.java
├── repository/
│   └── ProductRepository.java
├── service/
│   └── FakeStoreService.java
└── NaineyApplication.java
```

## How to Run the Project

1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Configure the required Java SDK and Maven dependencies.
4. Start the MySQL server.
5. Create a database named `items`.

```sql
CREATE DATABASE IF NOT EXISTS items;
```

6. Configure the `DB_PASSWORD` environment variable with your MySQL password.
7. Update the database username if required.
8. Run `NaineyApplication.java`.
9. Access the application at:

```text
http://localhost:8080/products
```

## API Testing

The APIs were manually tested using Chrome and cURL commands.

| Test | Result |
|------|--------|
| FakeStore - All Products | Passed |
| FakeStore - Single Product | Passed |
| GET Products | Passed |
| POST Product | Passed |
| PUT Product | Passed |
| PATCH Product | Passed |
| DELETE Product | Passed |
| Input Validation | Passed |
| Exception Handling | Passed |
| Pagination Parameters | Passed |

## Security

The MySQL password is configured through an environment variable instead of being hardcoded in the source code. Local IDE configuration and generated build files are excluded using `.gitignore`.

## Author

**Nainey Saripudi**

HCL Java Full Stack Training Assignment

29 December 2026
