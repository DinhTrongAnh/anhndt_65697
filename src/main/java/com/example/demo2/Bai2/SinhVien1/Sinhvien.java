package com.example.demo2.Bai2.SinhVien1;

public class Sinhvien {
    private String maSV;
    private String ten;
    private int tuoi;
    private float diemTrungBinh;
    private int kyHoc;
    private String chuyenNganh;
    public Sinhvien(){}

    public  Sinhvien( String maSV, String ten, int tuoi, float diemTrungBinh, int kyHoc, String chuyenNganh){
        this.maSV = maSV;
        this.ten = ten;
        this.tuoi =tuoi;
        this.diemTrungBinh = diemTrungBinh;
        this.kyHoc = kyHoc;
        this.chuyenNganh = chuyenNganh;
    }

    public String getMaSV(){return  maSV;}
    public void setMaSV(String maSV){ this.maSV=maSV;}

    public String getTen(){return  ten;}
    public void setten(String ten){ this.ten=ten;}

    public int getTuoi(){return  tuoi;}
    public void setTuoi(int tuoi){ this.tuoi=tuoi;}

    public float getdiemTrungBinh(){return  diemTrungBinh;}
    public void setDiemTrungBinh(float diemTrungBinh){ this.diemTrungBinh=diemTrungBinh;}

    public int getKyHoc(){return kyHoc;}
    public void setKyHoc(int KyHoc){ this.kyHoc=KyHoc;}

    public String getchuyenNganh(){return  chuyenNganh;}
    public void setchuyenNganh(String chuyenNganh){ this.chuyenNganh=chuyenNganh;}
}
