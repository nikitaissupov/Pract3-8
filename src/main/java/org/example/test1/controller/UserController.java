package org.example.test1.controller;

import org.example.test1.entity.User;
import org.example.test1.exception.MyException;
import org.example.test1.repository.UserRepository;
import org.example.test1.repository.criteria_api.MyRepositoryImpl;
import org.example.test1.repository.criteria_api.MyUserRepository;
import org.example.test1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    private UserRepository userRepository;
    private MyUserRepository myUserRepository;
    @Autowired
    private UserService userService;

    @Autowired
    public UserController(UserRepository userRepository, MyRepositoryImpl myUserRepository) {
        this.userRepository = userRepository;
        this.myUserRepository = myUserRepository;
    }

    @GetMapping("/user/find")
    public List<User> findUserByNameAndEmail(@RequestParam String name, @RequestParam String email) {
        return myUserRepository.findByNameAndEmail(name, email);
    }

    @GetMapping("/find/user/{id}")
    public User findUserById(@PathVariable Long id) {
        return userRepository
                .findById(id)
                .orElseThrow(() -> new MyException("Пользователь не найден."));
    }

    @GetMapping("/create/user")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        try {
            return new ResponseEntity<>(userRepository.save(user), HttpStatusCode.valueOf(201));
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }

    @GetMapping("/create/full/user")
    public ResponseEntity<String> createFullUser(@RequestBody User user) {
        try {
            userService.createUser(user);
            return new ResponseEntity<>("User create!", HttpStatusCode.valueOf(201));
        } catch (RuntimeException e) {
            return ResponseEntity.internalServerError().body(null);
        }
    }
}
