package com.example.demo.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Product;

import java.util.List;

@Repository
public interface ProductRepository extends MongoRepository<Product, String> {
    
    // Tìm kiếm sản phẩm theo tên (có chứa từ khóa, không phân biệt hoa thường)
    // Ví dụ: tìm "Nike" ra "Nike Air Force", "Giày Nike"...
    List<Product> findByTenGiayContainingIgnoreCase(String keyword);

    // Tìm sản phẩm theo id danh mục (để lọc giày Thể Thao, Giày Tây...)
    List<Product> findByDanhMucId(String danhMucId);
    
    // Tìm sản phẩm theo thương hiệu (để lọc Nike, Adidas...)
    List<Product> findByThuongHieuId(String thuongHieuId);
}