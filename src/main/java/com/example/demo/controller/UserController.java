package com.example.demo.controller;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entities.User;
import com.example.demo.repositories.UserRepository;

@RestController
@RequestMapping("/api")
public class UserController {

    private final PasswordEncoder ps;
    private final UserRepository repo;

    public UserController(UserRepository repo, PasswordEncoder ps) {
        this.repo = repo;
        this.ps = ps;
    }

    @GetMapping("/hi")
    public String hi() {
        return "Hey im anass";
    }

    @GetMapping("/login")
    public String login() {
        return "login page";
    }

    @GetMapping("/users")
    public List<User> users() {
        return repo.findAll();
    }

    @PostMapping("/register")
    public User register(@RequestBody User u) {
        u.setPassword(ps.encode(u.getPassword()));
        return repo.save(u);
    }
}
