package org.example.test1;

import org.example.test1.entity.Product;
import org.example.test1.entity.User;
import org.example.test1.repository.criteria_api.MyProductRepository;
import org.example.test1.repository.criteria_api.MyUserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@Transactional
public class MyRepositoryTest {
    @Autowired
    @Qualifier(value = "myRepositoryImpl")
    private MyUserRepository myUserRepository;

    @Autowired
    @Qualifier(value = "myRepositoryImpl")
    private MyProductRepository myProductRepository;

    @Test
    void findByNameAndEmail_positive() {
        User user = new User();
        user.setName("Ivan");
        user.setEmail("ivan@test.com");
        List<User> users = myUserRepository.findByNameAndEmail("Ivan", "ivan@test.com");
        assertNotNull(users);
    }

    @Test
    void findAllByOrderId_negative() {
        List<Product> products = myProductRepository.findAllByOrderId(999L);
        assertTrue(products.isEmpty());
    }

}
