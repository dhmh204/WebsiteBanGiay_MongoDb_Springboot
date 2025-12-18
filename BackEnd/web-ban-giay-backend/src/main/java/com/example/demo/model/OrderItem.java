package com.example.demo.model;

import lombok.Data;

@Data
public class OrderItem {
    private String productId;
    private String tenSanPham;
    private Integer size;
    private String color;
    private Integer soLuong;
    private Double giaLucMua;
	public String getProductId() {
		return productId;
	}
	public void setProductId(String productId) {
		this.productId = productId;
	}
	public String getTenSanPham() {
		return tenSanPham;
	}
	public void setTenSanPham(String tenSanPham) {
		this.tenSanPham = tenSanPham;
	}
	public Integer getSize() {
		return size;
	}
	public void setSize(Integer size) {
		this.size = size;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public Integer getSoLuong() {
		return soLuong;
	}
	public void setSoLuong(Integer soLuong) {
		this.soLuong = soLuong;
	}
	public Double getGiaLucMua() {
		return giaLucMua;
	}
	public void setGiaLucMua(Double giaLucMua) {
		this.giaLucMua = giaLucMua;
	}
    
}