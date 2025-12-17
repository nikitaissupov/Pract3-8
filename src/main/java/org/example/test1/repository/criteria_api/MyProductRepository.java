package org.example.test1.repository.criteria_api;

import org.example.test1.entity.Product;

import java.util.List;

public interface MyProductRepository {
    List<Product> findAllByOrderId(Long orderId);
}
