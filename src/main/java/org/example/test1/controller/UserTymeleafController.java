package org.example.test1.controller;

import org.example.test1.entity.User;
import org.example.test1.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class UserTymeleafController {
    @Autowired
    private UserService userService;

    @GetMapping("/login/user")
    public String login() {
        return "login_page";
    }

    @GetMapping("/create")
    public String createUser(Model model) {
        User createUser = new User();
        model.addAttribute("user", createUser);
        return "register_page";
    }

    @PostMapping("/create/user")
    public String addUser(@ModelAttribute User user) {
        userService.createUser(user);
        return "redirect:/login/user";
    }

    @GetMapping("/home/auth/user")
    public String homePage(Authentication authentication, Model model) {
        User authUser = userService.findUserByEmail(authentication.getName());
        model.addAttribute("user", authUser);
        System.out.println(authentication.getAuthorities());
        return "home_page";
    }
}
