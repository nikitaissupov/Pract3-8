package org.example.test1.controller;

import org.example.test1.entity.Product;
import org.example.test1.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ProductTymeleafController {
    private ProductRepository productRepository;

    @Autowired
    public ProductTymeleafController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/get/all/products")
    public String getAllProduct(Model model) {
        List<Product> productList = productRepository.findAll();
        model.addAttribute("products", productList);
        return "product";
    }
}
