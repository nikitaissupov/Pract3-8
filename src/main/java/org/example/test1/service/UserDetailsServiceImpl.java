package org.example.test1.service;

import org.example.test1.entity.Roles;
import org.example.test1.entity.User;
import org.example.test1.exception.MyException;
import org.example.test1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    private User findUserByEmail(String email) {
        return userRepository
                .findUserByEmail(email)
                .orElseThrow(() -> new MyException("User not found."));
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User findUser = findUserByEmail(username);
        return org.springframework.security.core.userdetails.User
                .builder()
                .username(findUser.getEmail())
                .password(findUser.getPassword())
                .roles(findUser.getRolesSet().stream().map(Roles::getName).toArray(String[]::new))
                .build();
    }
}
