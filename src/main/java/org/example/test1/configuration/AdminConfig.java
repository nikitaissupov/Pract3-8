package org.example.test1.configuration;

import org.example.test1.entity.Roles;
import org.example.test1.entity.User;
import org.example.test1.repository.RoleRepository;
import org.example.test1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;
import java.util.Set;

@Configuration
public class AdminConfig {
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Value("${admin.name}")
    private String name;

    @Value("${admin.email}")
    private String email;

    @Value("${admin.password}")
    private String password;

    @Bean
    public CommandLineRunner createAdmin(UserService userService, RoleRepository roleRepository) {
        return args -> {
            try {
                userService.findUserByEmail(email);
            } catch (Exception e) {
                User admin = new User();
                admin.setName(name);
                admin.setEmail(email);
                admin.setPassword(password);

                Roles roleAdmin = roleRepository
                        .findRolesByName("ADMIN")
                        .orElse(null);
                if (roleAdmin == null)
                    return;
                admin.setRolesSet(Set.of(roleAdmin));
                userService.createUser(admin);
                System.out.println("Admin is create!");
            }
        };
    }
}
