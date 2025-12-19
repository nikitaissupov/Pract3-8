package org.example.test1.repository.criteria_api;

import org.example.test1.entity.User;

import java.util.List;

public interface MyUserRepository {
    List<User> findByNameAndEmail(String name, String email);
}
