package com.example.demo.model;
import lombok.Data;

@Data
public class Address {
    private String id;             
    private String soNhaTenDuong;
    private String phuongXa;
    private String quanHuyen;
    private String tinhTP;
    private boolean macDinh;
    
    private String sdtNguoiNhan;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getSoNhaTenDuong() {
		return soNhaTenDuong;
	}

	public void setSoNhaTenDuong(String soNhaTenDuong) {
		this.soNhaTenDuong = soNhaTenDuong;
	}

	public String getPhuongXa() {
		return phuongXa;
	}

	public void setPhuongXa(String phuongXa) {
		this.phuongXa = phuongXa;
	}

	public String getQuanHuyen() {
		return quanHuyen;
	}

	public void setQuanHuyen(String quanHuyen) {
		this.quanHuyen = quanHuyen;
	}

	public String getTinhTP() {
		return tinhTP;
	}

	public void setTinhTP(String tinhTP) {
		this.tinhTP = tinhTP;
	}

	public boolean isMacDinh() {
		return macDinh;
	}

	public void setMacDinh(boolean macDinh) {
		this.macDinh = macDinh;
	}

	public String getSdtNguoiNhan() {
		return sdtNguoiNhan;
	}

	public void setSdtNguoiNhan(String sdtNguoiNhan) {
		this.sdtNguoiNhan = sdtNguoiNhan;
	} 
    
}