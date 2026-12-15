package com.example.demo2.Bai2.SanPham1;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {

    private List<Sanpham> danhSach = new ArrayList<>();

    // Them san pham
    public void them(Sanpham sp) {

        if (sp == null) {
            throw new IllegalArgumentException("San pham khong duoc null");
        }

        if (sp.getMaSP() == null || sp.getMaSP().trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong");
        }

        if (sp.getTenSP() == null || sp.getTenSP().trim().isEmpty()) {
            throw new IllegalArgumentException("Ten san pham khong duoc de trong");
        }

        if (sp.getSoLuong() < 0) {
            throw new IllegalArgumentException("So luong khong duoc am");
        }

        if (sp.getDonGia() < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am");
        }

        if (sp.getDanhMuc() == null || sp.getDanhMuc().trim().isEmpty()) {
            throw new IllegalArgumentException("Danh muc khong duoc de trong");
        }

        if (sp.getThuongHieu() == null || sp.getThuongHieu().trim().isEmpty()) {
            throw new IllegalArgumentException("Thuong hieu khong duoc de trong");
        }

        if (timTheoMa(sp.getMaSP()) != null) {
            throw new IllegalArgumentException("Ma san pham da ton tai");
        }

        danhSach.add(sp);
    }

    // Tim san pham theo ma
    public Sanpham timTheoMa(String maSP) {

        if (maSP == null || maSP.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong");
        }

        for (Sanpham sp : danhSach) {
            if (sp.getMaSP().equals(maSP)) {
                return sp;
            }
        }

        return null;
    }
    // Tim kiem san pham theo ten
    public List<Sanpham> timTheoTen(String tenSP) {

        if (tenSP == null || tenSP.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten san pham khong duoc de trong");
        }

        List<Sanpham> ketQua = new ArrayList<>();

        for (Sanpham sp : danhSach) {
            if (sp.getTenSP().toLowerCase().contains(tenSP.trim().toLowerCase())) {
                ketQua.add(sp);
            }
        }

        return ketQua;
    }

    // Tim kiem san pham theo danh muc
    public List<Sanpham> timTheoDanhMuc(String danhMuc) {

        if (danhMuc == null || danhMuc.trim().isEmpty()) {
            throw new IllegalArgumentException("Danh muc khong duoc de trong");
        }

        List<Sanpham> ketQua = new ArrayList<>();

        for (Sanpham sp : danhSach) {
            if (sp.getDanhMuc().equalsIgnoreCase(danhMuc.trim())) {
                ketQua.add(sp);
            }
        }

        return ketQua;
    }

    // Tim kiem san pham theo thuong hieu
    public List<Sanpham> timTheoThuongHieu(String thuongHieu) {

        if (thuongHieu == null || thuongHieu.trim().isEmpty()) {
            throw new IllegalArgumentException("Thuong hieu khong duoc de trong");
        }

        List<Sanpham> ketQua = new ArrayList<>();

        for (Sanpham sp : danhSach) {
            if (sp.getThuongHieu().equalsIgnoreCase(thuongHieu.trim())) {
                ketQua.add(sp);
            }
        }

        return ketQua;
    }

    // Tim kiem san pham theo khoang don gia
    public List<Sanpham> timTheoKhoangDonGia(float giaMin, float giaMax) {

        if (giaMin < 0 || giaMax < 0 || giaMin > giaMax) {
            throw new IllegalArgumentException("Khoang don gia khong hop le");
        }

        List<Sanpham> ketQua = new ArrayList<>();

        for (Sanpham sp : danhSach) {
            if (sp.getDonGia() >= giaMin && sp.getDonGia() <= giaMax) {
                ketQua.add(sp);
            }
        }

        return ketQua;
    }

    // Tim kiem san pham theo khoang so luong
    public List<Sanpham> timTheoKhoangSoLuong(int soLuongMin, int soLuongMax) {

        if (soLuongMin < 0 || soLuongMax < 0 || soLuongMin > soLuongMax) {
            throw new IllegalArgumentException("Khoang so luong khong hop le");
        }

        List<Sanpham> ketQua = new ArrayList<>();

        for (Sanpham sp : danhSach) {
            if (sp.getSoLuong() >= soLuongMin && sp.getSoLuong() <= soLuongMax) {
                ketQua.add(sp);
            }
        }

        return ketQua;
    }

    // Tim kiem san pham theo don gia
    public List<Sanpham> timTheoDonGia(float donGia) {

        if (donGia < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am");
        }

        List<Sanpham> ketQua = new ArrayList<>();

        for (Sanpham sp : danhSach) {
            if (sp.getDonGia() == donGia) {
                ketQua.add(sp);
            }
        }

        return ketQua;
    }

    // Sua san pham
    // Sua toan bo thong tin san pham theo ma
    public void sua(Sanpham spMoi) {

        if (spMoi == null) {
            throw new IllegalArgumentException("San pham khong duoc null");
        }

        if (spMoi.getMaSP() == null || spMoi.getMaSP().trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong");
        }

        if (spMoi.getTenSP() == null || spMoi.getTenSP().trim().isEmpty()) {
            throw new IllegalArgumentException("Ten san pham khong duoc de trong");
        }

        if (spMoi.getSoLuong() < 0) {
            throw new IllegalArgumentException("So luong khong duoc am");
        }

        if (spMoi.getDonGia() < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am");
        }

        if (spMoi.getDanhMuc() == null || spMoi.getDanhMuc().trim().isEmpty()) {
            throw new IllegalArgumentException("Danh muc khong duoc de trong");
        }

        if (spMoi.getThuongHieu() == null || spMoi.getThuongHieu().trim().isEmpty()) {
            throw new IllegalArgumentException("Thuong hieu khong duoc de trong");
        }

        Sanpham spCu = timTheoMa(spMoi.getMaSP());

        if (spCu == null) {
            throw new IllegalArgumentException("Khong tim thay san pham");
        }

        spCu.setTenSP(spMoi.getTenSP());
        spCu.setSoLuong(spMoi.getSoLuong());
        spCu.setDonGia(spMoi.getDonGia());
        spCu.setDanhMuc(spMoi.getDanhMuc());
        spCu.setThuongHieu(spMoi.getThuongHieu());
    }
    // Sua ten san pham theo ma
    public void suaTen(String maSP, String tenMoi) {

        if (maSP == null || maSP.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong");
        }

        if (tenMoi == null || tenMoi.trim().isEmpty()) {
            throw new IllegalArgumentException("Ten san pham moi khong duoc de trong");
        }

        Sanpham sp = timTheoMa(maSP);

        if (sp == null) {
            throw new IllegalArgumentException("Khong tim thay san pham");
        }

        sp.setTenSP(tenMoi);
    }

    // Sua so luong san pham theo ma
    public void suaSoLuong(String maSP, int soLuongMoi) {

        if (maSP == null || maSP.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong");
        }

        if (soLuongMoi < 0) {
            throw new IllegalArgumentException("So luong khong duoc am");
        }

        Sanpham sp = timTheoMa(maSP);

        if (sp == null) {
            throw new IllegalArgumentException("Khong tim thay san pham");
        }

        sp.setSoLuong(soLuongMoi);
    }

    // Sua don gia san pham theo ma
    public void suaDonGia(String maSP, float donGiaMoi) {

        if (maSP == null || maSP.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong");
        }

        if (donGiaMoi < 0) {
            throw new IllegalArgumentException("Don gia khong duoc am");
        }

        Sanpham sp = timTheoMa(maSP);

        if (sp == null) {
            throw new IllegalArgumentException("Khong tim thay san pham");
        }

        sp.setDonGia(donGiaMoi);
    }

    // Sua danh muc san pham theo ma
    public void suaDanhMuc(String maSP, String danhMucMoi) {

        if (maSP == null || maSP.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong");
        }

        if (danhMucMoi == null || danhMucMoi.trim().isEmpty()) {
            throw new IllegalArgumentException("Danh muc moi khong duoc de trong");
        }

        Sanpham sp = timTheoMa(maSP);

        if (sp == null) {
            throw new IllegalArgumentException("Khong tim thay san pham");
        }

        sp.setDanhMuc(danhMucMoi);
    }

    // Sửa thương hiệu sản phẩm theo mã
    public void suaThuongHieu(String maSP, String thuongHieuMoi) {

        if (maSP == null || maSP.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong");
        }

        if (thuongHieuMoi == null || thuongHieuMoi.trim().isEmpty()) {
            throw new IllegalArgumentException("Thuong hieu khong duoc de trong");
        }

        Sanpham sp = timTheoMa(maSP);

        if (sp == null) {
            throw new IllegalArgumentException("Khong tim thay san pham");
        }

        sp.setThuongHieu(thuongHieuMoi);
    }

    // Xoa san pham theo ma
    public void xoa(String maSP) {

        if (maSP == null || maSP.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma san pham khong duoc de trong");
        }

        Sanpham sp = timTheoMa(maSP);

        if (sp == null) {
            throw new IllegalArgumentException("Khong tim thay san pham");
        }

        danhSach.remove(sp);
    }

    // Lay danh sach san pham
    public List<Sanpham> getDanhSach() {
        return danhSach;
    }
}