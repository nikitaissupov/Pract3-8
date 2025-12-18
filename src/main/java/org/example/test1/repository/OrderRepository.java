package org.example.test1.repository;

import org.example.test1.entity.Order;
import org.example.test1.entity.Product;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.List;

@RepositoryRestResource
public interface OrderRepository extends CrudRepository<Order, Long> {
    @Query("SELECT p FROM Product p WHERE p.order.id = :orderId")
    List<Product> findAllByOrderId(@Param("orderId") Long orderId);
}
