package com.example.produtosapi.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.example.produtosapi.model.Product;
import com.example.produtosapi.repository.ProductRepository;
import com.example.produtosapi.util.Pagination;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController // Indica que a classe é um controlador REST, ou seja, que será responsável por receber as requisições HTTP e retornar as respostas
@RequestMapping("products")
public class ProductController {
  private final ProductRepository productRepository;

  public ProductController(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }

  @PostMapping
  public Product save(@RequestBody Product newProduct) {
    if (newProduct.getId() != null && productRepository.existsById(newProduct.getId())) {
      throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Product already exists");
    }
    newProduct.setId(UUID.randomUUID().toString());
    productRepository.save(newProduct);
    return newProduct;
  }

  @GetMapping("/{id}")
  public Product findById(@PathVariable String id) {
    return productRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));
  }

  @GetMapping
  public Pagination<Product> findAll(
      @RequestParam(defaultValue = "1", required = false) String page,
      @RequestParam(defaultValue = "10", required = false) String pageSize) {
    List<Product> products = productRepository.findAll();
    if (products.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Products not found");
    }
    return Pagination.create(products, Integer.parseInt(page), Integer.parseInt(pageSize));
  }

  @DeleteMapping("/{id}")
  public void delete(@PathVariable String id) {
    if (!productRepository.existsById(id)) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found");
    }
    productRepository.deleteById(id);
  }

  @PatchMapping("/{id}")
  public Product update(@PathVariable String id, @RequestBody Product product) {
    Product productToUpdate = productRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found"));

    productToUpdate.setName(product.getName() != null ? product.getName() : productToUpdate.getName());
    productToUpdate
        .setDescription(product.getDescription() != null ? product.getDescription() : productToUpdate.getDescription());
    productToUpdate.setPrice(product.getPrice() != null ? product.getPrice() : productToUpdate.getPrice());
    productRepository.save(productToUpdate);
    return productToUpdate;
  }

  @GetMapping("/search")
  public Pagination<Product> search(@RequestParam String search,
      @RequestParam(defaultValue = "1", required = false) String page,
      @RequestParam(defaultValue = "10", required = false) String pageSize) {
    List<Product> filteredProducts = productRepository.findAll().stream()
        .filter(product -> product.getName().toLowerCase().contains(search.toLowerCase())
            || product.getDescription().toLowerCase().contains(search.toLowerCase()))
        .toList();
    if (filteredProducts.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Products not found");
    }
    return Pagination.create(filteredProducts, Integer.parseInt(page), Integer.parseInt(pageSize));
  }
}
