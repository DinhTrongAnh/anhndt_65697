package com.example.demo2.Bai2;

public class CauThu {
    private String maCT;
    private String hoTen;
    private int tuoi;
    private int soAo;
    private String viTri;

    public CauThu(String maCT, String hoTen, int tuoi, int soAo, String viTri) {
        this.maCT = maCT;
        this.hoTen = hoTen;
        this.tuoi = tuoi;
        this.soAo = soAo;
        this.viTri = viTri;
    }

    public String getMaCT() {
        return maCT;
    }

    public String getHoTen() {
        return hoTen;
    }

    public int getTuoi() {
        return tuoi;
    }

    public int getSoAo() {
        return soAo;
    }

    public String getViTri() {
        return viTri;
    }
}