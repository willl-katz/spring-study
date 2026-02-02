package com.example.produtosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.produtosapi.model.Product;

public interface ProductRepository extends JpaRepository<Product, String> {
}
