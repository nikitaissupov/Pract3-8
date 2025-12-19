package org.example.test1;

import org.example.test1.entity.Order;
import org.example.test1.entity.Product;
import org.example.test1.repository.OrderRepository;
import org.example.test1.repository.ProductRepository;
import org.example.test1.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class OrderServiceTransactionTest {
    @Autowired
    private OrderService orderService;
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;

    @Test
    void createOrderWithProducts_success() {
        Order order = new Order(LocalDateTime.now(), 200.0, true);
        Product product = new Product("Prod", "Desc", 200.0, 5);

        orderService.createOrder(order, List.of(product));

        assertEquals(1, orderRepository.count());
        assertEquals(1, productRepository.count());
    }

    @Test
    void createOrderWithProducts_rollbackOnError() {
        Order order = new Order(LocalDateTime.now(), 200.0, true);
        Product product = new Product("Prod", "Desc", 200.0, 5);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> orderService.createOrder(order, List.of(product, null))
        );

        assertEquals("Product is null", exception.getMessage());

        assertEquals(0, orderRepository.count());
        assertEquals(0, productRepository.count());
    }
}
