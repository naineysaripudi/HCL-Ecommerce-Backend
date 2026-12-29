
package com.hcl.Nainey.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class FakeStoreService {

    private final RestClient restClient = RestClient.builder()
            .baseUrl("https://fakestoreapi.com")
            .build();

    public String getAllProducts() {
        return restClient.get()
                .uri("/products")
                .retrieve()
                .body(String.class);
    }

    public String getProductById(Integer id) {
        return restClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .body(String.class);
    }
}
