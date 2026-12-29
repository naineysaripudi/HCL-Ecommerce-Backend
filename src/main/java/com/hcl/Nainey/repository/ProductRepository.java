package com.hcl.Nainey.repository;

import com.hcl.Nainey.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository

        extends JpaRepository<Product, Integer> {

}