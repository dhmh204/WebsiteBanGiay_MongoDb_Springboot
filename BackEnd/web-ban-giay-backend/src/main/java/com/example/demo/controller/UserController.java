package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;

import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserRepository userRepo;

    // Đăng ký tài khoản
    @PostMapping("/register")
    public User register(@RequestBody User user) {
      
        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("Email đã tồn tại!");
        }
        user.setRole("CUSTOMER"); 
        return userRepo.save(user);
    }

    @PostMapping("/login")
    public User login(@RequestBody User loginData) {
        Optional<User> user = userRepo.findByEmail(loginData.getEmail());
        if (user.isPresent() && user.get().getMatKhau().equals(loginData.getMatKhau())) {
            return user.get(); // Đăng nhập thành công
        }
        return null; // Đăng nhập thất bại
    }
    
   
    @GetMapping("/{id}")
    public User getProfile(@PathVariable String id) {
        return userRepo.findById(id).orElse(null);
    }
}