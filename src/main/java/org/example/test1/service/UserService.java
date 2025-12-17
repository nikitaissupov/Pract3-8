package org.example.test1.service;

import org.example.test1.entity.User;
import org.example.test1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private UserRepository userRepository;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void createUser(User user) {
        Long count = 0l;
        Long id = count + 1;
        user.setId(id);
        userRepository.createUser(user);
    }

    public User findUserById(Long id) {
        return userRepository.getUserById(id);
    }

    public List<User> findAllUser() {
        return userRepository.getAllUser();
    }

    public void updateUserById(Long id, User user) {
        userRepository.updateUserById(id, user);
    }

    public void deleteUserById(Long id) {
        userRepository.deleteUserById(id);
    }
}
