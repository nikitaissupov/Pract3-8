package org.example.test1.service;

import org.example.test1.entity.Roles;
import org.example.test1.entity.User;
import org.example.test1.exception.MyException;
import org.example.test1.repository.RoleRepository;
import org.example.test1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.management.relation.Role;
import java.util.List;
import java.util.Set;

@Service
public class UserService {
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> findByNameAndEmail(String name, String email) {
        return userRepository.findByNameAndEmail(name, email);
    }

    private Roles defaultRole(String name) {
        return roleRepository
                .findRolesByName(name)
                .orElseThrow(() -> new MyException("Role is not found."));
    }

    public void createUser(User user) {
        if (user.getRolesSet() == null || user.getRolesSet().isEmpty()) {
            Roles defaultRole = defaultRole("USER");
            user.setRolesSet(Set.of(defaultRole));
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User createUser = userRepository.save(user);
        System.out.println(createUser);
        System.out.println(createUser.getRolesSet());
    }

    public User findUserByEmail(String eamil) {
        return userRepository.findUserByEmail(eamil).orElseThrow(() -> new MyException("User not found."));
    }
}
