package org.example.test1.repository;

import org.example.test1.entity.Product;
import org.example.test1.repository.criteria_api.MyProductRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Optional;

@RepositoryRestResource
public interface ProductRepository extends JpaRepository<Product, Long> , MyProductRepository {
    Optional<Product> findProductByNameAndPrice(String name, double price);
}
