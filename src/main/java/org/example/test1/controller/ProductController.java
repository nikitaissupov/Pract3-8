package org.example.test1.controller;

import org.example.test1.entity.Product;
import org.example.test1.repository.ProductRepository;
import org.example.test1.repository.criteria_api.MyProductRepository;
import org.example.test1.repository.criteria_api.MyRepositoryImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private ProductRepository productRepository;
    private MyProductRepository myProductRepository;

    @Autowired
    public ProductController(ProductRepository productRepository, MyRepositoryImpl myProductRepository) {
        this.productRepository = productRepository;
        this.myProductRepository = myProductRepository;
    }

    @GetMapping("/products/by-order")
    public List<Product> findProductByOrderId(@RequestParam Long idOrder) {
        return myProductRepository.findAllByOrderId(idOrder);
    }

    @PostMapping("/create/product")
    public ResponseEntity<Product> createProduct(@RequestBody Product product) {
        try {
            return new ResponseEntity<>(productRepository.save(product), HttpStatusCode.valueOf(201));
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }
}
