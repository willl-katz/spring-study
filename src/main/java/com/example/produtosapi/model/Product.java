package com.example.produtosapi.model;

import lombok.Data;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "products")
@Data // Lombok annotation para gerar getters, setters, equals, hashCode e toString
public class Product {
  @Id
  private String id;

  @Column(name = "name")
  private String name;

  @Column(name = "description")
  private String description;
  
  @Column(name = "price")
  private Double price;
}
