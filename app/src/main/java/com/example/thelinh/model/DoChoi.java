package com.example.thelinh.model;

public class DoChoi {
    private int maDoChoi;
    private String tenDoChoi;
    private int maLoai;
    private int luaTuoi;
    private String hinhAnh;
    private double gia;
    private String tenLoai; // Để lưu tên loại sau khi JOIN

    public DoChoi() {
    }

    public DoChoi(int maDoChoi, String tenDoChoi, int maLoai, int luaTuoi, String hinhAnh, double gia) {
        this.maDoChoi = maDoChoi;
        this.tenDoChoi = tenDoChoi;
        this.maLoai = maLoai;
        this.luaTuoi = luaTuoi;
        this.hinhAnh = hinhAnh;
        this.gia = gia;
    }

    public int getMaDoChoi() {
        return maDoChoi;
    }

    public void setMaDoChoi(int maDoChoi) {
        this.maDoChoi = maDoChoi;
    }

    public String getTenDoChoi() {
        return tenDoChoi;
    }

    public void setTenDoChoi(String tenDoChoi) {
        this.tenDoChoi = tenDoChoi;
    }

    public int getMaLoai() {
        return maLoai;
    }

    public void setMaLoai(int maLoai) {
        this.maLoai = maLoai;
    }

    public int getLuaTuoi() {
        return luaTuoi;
    }

    public void setLuaTuoi(int luaTuoi) {
        this.luaTuoi = luaTuoi;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public String getTenLoai() {
        return tenLoai;
    }

    public void setTenLoai(String tenLoai) {
        this.tenLoai = tenLoai;
    }
}
