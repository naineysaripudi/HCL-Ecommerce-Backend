
package com.hcl.Nainey.controller;

import com.hcl.Nainey.model.Product;
import com.hcl.Nainey.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import com.hcl.Nainey.exception.ProductNotFoundException;
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Create Product
    @PostMapping
    public ResponseEntity<Product> save(
            @Valid @RequestBody Product product) {

        product.setId(null);
        Product savedProduct = productRepository.save(product);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedProduct);
    }

    // Get All Products with Pagination
    @GetMapping
    public ResponseEntity<Page<Product>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        if (page < 0 || size < 1 || size > 100) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid page number or page size");
        }

        Page<Product> products = productRepository.findAll(
                PageRequest.of(page, size));

        return ResponseEntity.ok(products);
    }

    // Get Product By ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(findProduct(id));
    }

    // Update Product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable Integer id,
            @Valid @RequestBody Product product) {

        Product existingProduct = findProduct(id);

        existingProduct.setName(product.getName());
        existingProduct.setQty(product.getQty());
        existingProduct.setPrice(product.getPrice());

        return ResponseEntity.ok(
                productRepository.save(existingProduct));
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductById(
            @PathVariable Integer id) {

        Product existingProduct = findProduct(id);

        productRepository.delete(existingProduct);

        return ResponseEntity.noContent().build();
    }

    // Partial Update
    @PatchMapping("/{id}")
    public ResponseEntity<Product> patchProduct(
            @PathVariable Integer id,
            @RequestBody Product product) {

        Product existingProduct = findProduct(id);

        if (product.getName() != null) {
            if (product.getName().isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Product name cannot be empty");
            }
            existingProduct.setName(product.getName());
        }

        if (product.getQty() != null) {
            if (product.getQty() < 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Quantity cannot be negative");
            }
            existingProduct.setQty(product.getQty());
        }

        if (product.getPrice() != null) {
            if (product.getPrice() < 0) {
                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Price cannot be negative");
            }
            existingProduct.setPrice(product.getPrice());
        }

        return ResponseEntity.ok(
                productRepository.save(existingProduct));
    }

    // Find Product or Throw Exception
    private Product findProduct(Integer id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product not found with ID: " + id));
    }
}
