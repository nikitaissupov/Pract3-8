package org.example.test1;

import org.example.test1.entity.Order;
import org.example.test1.entity.Product;
import org.example.test1.repository.OrderRepository;
import org.example.test1.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
public class OrderRepositoryTest {
    @Autowired
    private OrderRepository orderRepository;
    @Autowired
    private ProductRepository productRepository;

    @Test
    void testFindAllByOrderIdPositive() {
        Order order = new Order(LocalDateTime.now(), 100.0, true);
        orderRepository.save(order);

        Product product = new Product("Product1", "Desc", 50.0, 10);
        product.setOrder(order);
        productRepository.save(product);

        List<Product> productList = orderRepository.findAllByOrderId(order.getId());
        assertEquals(1, productList.size());
        assertEquals("Product1", productList.get(0).getName());
    }

    @Test
    void testFindAllByOrderIdNegative() {
        List<Product> productList = orderRepository.findAllByOrderId(999l);
        assertTrue(productList.isEmpty());
    }
}
