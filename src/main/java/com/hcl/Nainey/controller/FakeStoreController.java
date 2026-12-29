
package com.hcl.Nainey.controller;

import com.hcl.Nainey.service.FakeStoreService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fakestore")
public class FakeStoreController {

    private final FakeStoreService fakeStoreService;

    public FakeStoreController(FakeStoreService fakeStoreService) {
        this.fakeStoreService = fakeStoreService;
    }

    @GetMapping(value = "/products", produces = "application/json")
    public ResponseEntity<String> getAllProducts() {
        return ResponseEntity.ok(
                fakeStoreService.getAllProducts());
    }

    @GetMapping(value = "/products/{id}", produces = "application/json")
    public ResponseEntity<String> getProductById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(
                fakeStoreService.getProductById(id));
    }
}
