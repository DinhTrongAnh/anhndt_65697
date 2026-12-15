package com.example.demo2.Bai2.NhanVien1;

public class Nhanvien {

    private String maNV;
    private String ten;
    private int tuoi;
    private float luong;
    private String phongBan;
    private String chucVu;

    public Nhanvien(String maNV, String ten, int tuoi,
                    float luong, String phongBan, String chucVu) {
        this.maNV = maNV;
        this.ten = ten;
        this.tuoi = tuoi;
        this.luong = luong;
        this.phongBan = phongBan;
        this.chucVu = chucVu;
    }

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public int getTuoi() {
        return tuoi;
    }

    public void setTuoi(int tuoi) {
        this.tuoi = tuoi;
    }

    public float getLuong() {
        return luong;
    }

    public void setLuong(float luong) {
        this.luong = luong;
    }

    public String getPhongBan() {
        return phongBan;
    }

    public void setPhongBan(String phongBan) {
        this.phongBan = phongBan;
    }

    public String getChucVu() {
        return chucVu;
    }

    public void setChucVu(String chucVu) {
        this.chucVu = chucVu;
    }
}