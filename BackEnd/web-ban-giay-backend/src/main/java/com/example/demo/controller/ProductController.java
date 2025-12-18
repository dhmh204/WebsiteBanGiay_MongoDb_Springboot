package com.example.demo.controller;


import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import com.example.demo.model.Product;
import com.example.demo.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api") // Lưu ý: Để base là /api để khớp với code HTML
@CrossOrigin(origins = "*")
public class ProductController {

    @Autowired
    private ProductRepository productRepo;

    @Autowired
    private Cloudinary cloudinary;


    @GetMapping("/products")
    public List<Product> getAll() {
        return productRepo.findAll();
    }

    // 2. Lấy chi tiết 1 sản phẩm (cho trang Detail)
    @GetMapping("/products/{id}")
    public Product getDetail(@PathVariable String id) {
        return productRepo.findById(id).orElse(null);
    }

    // 3. Tạo sản phẩm mới
    @PostMapping("/products")
    public Product create(@RequestBody Product product) {
        product.setCreatedAt(new java.util.Date());
        return productRepo.save(product);
    }

    // 4. API Upload ảnh (Giữ nguyên đường dẫn /api/upload cho khớp HTML)
    @PostMapping("/upload")
    public String uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            Map uploadResult = cloudinary.uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            return uploadResult.get("secure_url").toString();
        } catch (IOException e) {
            throw new RuntimeException("Lỗi upload ảnh: " + e.getMessage());
        }
    }
}