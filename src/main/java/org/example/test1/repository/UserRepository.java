package org.example.test1.repository;

import org.example.test1.entity.User;

import java.util.List;

public interface UserRepository {
    void createUser(User user);
    User getUserById(Long id);
    List<User> getAllUser();
    void updateUserById(Long id, User user);
    void deleteUserById(Long id);
}
