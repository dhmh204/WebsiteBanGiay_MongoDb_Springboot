package com.example.demo.model;

import lombok.Data;

@Data
public class ProductVariant {
    private String color;
    private Integer size;
    private Integer soLuongTon;
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public Integer getSize() {
		return size;
	}
	public void setSize(Integer size) {
		this.size = size;
	}
	public Integer getStock() {
		return soLuongTon;
	}
	public void setStock(Integer stock) {
		this.soLuongTon = stock;
	}
    
}