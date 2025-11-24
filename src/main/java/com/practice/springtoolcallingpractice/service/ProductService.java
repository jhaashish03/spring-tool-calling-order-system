package com.practice.springtoolcallingpractice.service;

import com.practice.springtoolcallingpractice.entities.Product;
import com.practice.springtoolcallingpractice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

  private final ProductRepository productRepository;

  public ProductService(ProductRepository productRepository) {
    this.productRepository = productRepository;
  }
  public List<Product> getAllProducts(){
    return productRepository.findAll();
  }
  public UUID saveProduct(Product product) {
    return productRepository.saveAndFlush(product).getId();
  }

  public Product getProductById(UUID id) {
    return productRepository.findById(id).orElse(null);
  }

  public void deleteProductById(UUID id) {
    productRepository.deleteById(id);
  }

}
