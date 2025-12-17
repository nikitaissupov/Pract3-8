package org.example.test1.service;

import org.example.test1.entity.Product;
import org.example.test1.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> findAllProductByOrderId(Long id) {
        return productRepository.findAllByOrderId(id);
    }
}
