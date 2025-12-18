package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Category;
import com.example.demo.repository.CategoryRepository;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@CrossOrigin(origins = "*") // Cho phép Frontend gọi API
public class CategoryController {

    @Autowired
    private CategoryRepository categoryRepo;

    // Lấy tất cả danh mục
    @GetMapping
    public List<Category> getAll() {
        return categoryRepo.findAll();
    }

    // Tạo danh mục mới (dành cho Admin sau này)
    @PostMapping
    public Category create(@RequestBody Category category) {
        return categoryRepo.save(category);
    }
}