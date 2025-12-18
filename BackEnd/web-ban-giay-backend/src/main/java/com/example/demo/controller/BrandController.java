package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Brand;
import com.example.demo.repository.BrandRepository;

import java.util.List;

@RestController
@RequestMapping("/api/brands")
@CrossOrigin(origins = "*")
public class BrandController {

    @Autowired
    private BrandRepository brandRepo;

    @GetMapping
    public List<Brand> getAll() {
        return brandRepo.findAll();
    }

    @PostMapping
    public Brand create(@RequestBody Brand brand) {
        return brandRepo.save(brand);
    }
}