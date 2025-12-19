package org.example.test1.service;

import org.example.test1.entity.Order;
import org.example.test1.entity.Product;
import org.example.test1.repository.OrderRepository;
import org.example.test1.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderService {
    private OrderRepository orderRepository;
    private ProductRepository productRepository;

    @Autowired
    public OrderService(OrderRepository orderRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Order createOrder(Order order, List<Product> productList) {
        Order createOrder = orderRepository.save(order);

        for (Product product : productList) {
            if (product == null) {
                throw new RuntimeException("Product is null");
            }
            product.setOrder(createOrder);
            productRepository.save(product);
        }
        return createOrder;
    }
}
