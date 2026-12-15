package com.example.demo2.Bai2.NhanVien1;

import java.util.ArrayList;
import java.util.List;

public class NhanVienService {

    private List<Nhanvien> danhSach = new ArrayList<>();

    // Thêm nhân viên
    public void them(Nhanvien nv) {

        if (nv == null) {
            throw new IllegalArgumentException("Nhân viên không được null");
        }

        if (nv.getMaNV() == null || nv.getMaNV().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã nhân viên không được để trống");
        }

        if (nv.getTen() == null || nv.getTen().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên nhân viên không được để trống");
        }

        if (nv.getPhongBan() == null || nv.getPhongBan().trim().isEmpty()) {
            throw new IllegalArgumentException("Phòng ban không được để trống");
        }

        if (nv.getChucVu() == null || nv.getChucVu().trim().isEmpty()) {
            throw new IllegalArgumentException("Chức vụ không được để trống");
        }

        if (nv.getTuoi() < 18 || nv.getTuoi() > 60) {
            throw new IllegalArgumentException("Tuổi phải từ 18 đến 60");
        }

        if (nv.getLuong() < 0) {
            throw new IllegalArgumentException("Lương không được âm");
        }

        if (timTheoMa(nv.getMaNV()) != null) {
            throw new IllegalArgumentException("Mã nhân viên đã tồn tại");
        }

        danhSach.add(nv);
    }

    // Tìm nhân viên theo mã
    public Nhanvien timTheoMa(String maNV) {

        if (maNV == null || maNV.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã nhân viên không được để trống");
        }

        for (Nhanvien nv : danhSach) {
            if (nv.getMaNV().equals(maNV)) {
                return nv;
            }
        }

        return null;
    }
    public List<Nhanvien> timTheoTen(String ten) {
        if (ten == null || ten.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên nhân viên không được để trống");
        }

        List<Nhanvien> ketQua = new ArrayList<>();

        for (Nhanvien nv : danhSach) {
            if (nv.getTen().equalsIgnoreCase(ten)) {
                ketQua.add(nv);
            }
        }

        return ketQua;
    }

    public List<Nhanvien> timTheoPhongBan(String phongBan) {
        if (phongBan == null || phongBan.trim().isEmpty()) {
            throw new IllegalArgumentException("Phòng ban không được để trống");
        }

        List<Nhanvien> ketQua = new ArrayList<>();

        for (Nhanvien nv : danhSach) {
            if (nv.getPhongBan().equalsIgnoreCase(phongBan)) {
                ketQua.add(nv);
            }
        }

        return ketQua;
    }

    public List<Nhanvien> timTheoChucVu(String chucVu) {
        if (chucVu == null || chucVu.trim().isEmpty()) {
            throw new IllegalArgumentException("Chức vụ không được để trống");
        }

        List<Nhanvien> ketQua = new ArrayList<>();

        for (Nhanvien nv : danhSach) {
            if (nv.getChucVu().equalsIgnoreCase(chucVu)) {
                ketQua.add(nv);
            }
        }

        return ketQua;
    }
    public List<Nhanvien> timTheoKhoangLuong(float luongMin, float luongMax) {
        if (luongMin < 0 || luongMax < 0) {
            throw new IllegalArgumentException("Lương không được âm");
        }

        if (luongMin > luongMax) {
            throw new IllegalArgumentException("Khoảng lương không hợp lệ");
        }

        List<Nhanvien> ketQua = new ArrayList<>();

        for (Nhanvien nv : danhSach) {
            if (nv.getLuong() >= luongMin && nv.getLuong() <= luongMax) {
                ketQua.add(nv);
            }
        }

        return ketQua;
    }

    public List<Nhanvien> timTheoKhoangTuoi(int tuoiMin, int tuoiMax) {
        if (tuoiMin < 0 || tuoiMax < 0) {
            throw new IllegalArgumentException("Tuổi không được âm");
        }

        if (tuoiMin > tuoiMax) {
            throw new IllegalArgumentException("Khoảng tuổi không hợp lệ");
        }

        List<Nhanvien> ketQua = new ArrayList<>();

        for (Nhanvien nv : danhSach) {
            if (nv.getTuoi() >= tuoiMin && nv.getTuoi() <= tuoiMax) {
                ketQua.add(nv);
            }
        }

        return ketQua;
    }

    public List<Nhanvien> timTheoLuong(float luong) {
        if (luong < 0) {
            throw new IllegalArgumentException("Lương không được âm");
        }

        List<Nhanvien> ketQua = new ArrayList<>();

        for (Nhanvien nv : danhSach) {
            if (nv.getLuong() == luong) {
                ketQua.add(nv);
            }
        }

        return ketQua;
    }

    // Sửa nhân viên theo mã
    // Sửa toàn bộ thông tin nhân viên theo mã
    public void sua(Nhanvien nvMoi) {

        if (nvMoi == null) {
            throw new IllegalArgumentException("Nhân viên không được null");
        }

        if (nvMoi.getMaNV() == null || nvMoi.getMaNV().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã nhân viên không được để trống");
        }

        if (nvMoi.getTen() == null || nvMoi.getTen().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên nhân viên không được để trống");
        }

        if (nvMoi.getTuoi() < 18 || nvMoi.getTuoi() > 60) {
            throw new IllegalArgumentException("Tuổi phải từ 18 đến 60");
        }

        if (nvMoi.getLuong() < 0) {
            throw new IllegalArgumentException("Lương không được âm");
        }

        if (nvMoi.getPhongBan() == null || nvMoi.getPhongBan().trim().isEmpty()) {
            throw new IllegalArgumentException("Phòng ban không được để trống");
        }

        if (nvMoi.getChucVu() == null || nvMoi.getChucVu().trim().isEmpty()) {
            throw new IllegalArgumentException("Chức vụ không được để trống");
        }

        Nhanvien nvCu = timTheoMa(nvMoi.getMaNV());

        if (nvCu == null) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên");
        }

        nvCu.setTen(nvMoi.getTen());
        nvCu.setTuoi(nvMoi.getTuoi());
        nvCu.setLuong(nvMoi.getLuong());
        nvCu.setPhongBan(nvMoi.getPhongBan());
        nvCu.setChucVu(nvMoi.getChucVu());
    }

    public void suaTen(String maNV, String tenMoi) {
        if (maNV == null || maNV.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã nhân viên không được để trống");
        }

        if (tenMoi == null || tenMoi.trim().isEmpty()) {
            throw new IllegalArgumentException("Tên mới không được để trống");
        }

        Nhanvien nv = timTheoMa(maNV);

        if (nv == null) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên");
        }

        nv.setTen(tenMoi);
    }

    public void suaTuoi(String maNV, int tuoiMoi) {
        if (maNV == null || maNV.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã nhân viên không được để trống");
        }

        if (tuoiMoi < 18 || tuoiMoi > 60) {
            throw new IllegalArgumentException("Tuổi phải từ 18 đến 60");
        }

        Nhanvien nv = timTheoMa(maNV);

        if (nv == null) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên");
        }

        nv.setTuoi(tuoiMoi);
    }

    public void suaLuong(String maNV, float luongMoi) {
        if (maNV == null || maNV.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã nhân viên không được để trống");
        }

        if (luongMoi < 0) {
            throw new IllegalArgumentException("Lương không được âm");
        }

        Nhanvien nv = timTheoMa(maNV);

        if (nv == null) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên");
        }

        nv.setLuong(luongMoi);
    }

    public void suaPhongBan(String maNV, String phongBanMoi) {
        if (maNV == null || maNV.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã nhân viên không được để trống");
        }

        if (phongBanMoi == null || phongBanMoi.trim().isEmpty()) {
            throw new IllegalArgumentException("Phòng ban mới không được để trống");
        }

        Nhanvien nv = timTheoMa(maNV);

        if (nv == null) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên");
        }

        nv.setPhongBan(phongBanMoi);
    }
    public void suaChucVu(String maNV, String chucVuMoi) {
        if (maNV == null || maNV.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã nhân viên không được để trống");
        }

        if (chucVuMoi == null || chucVuMoi.trim().isEmpty()) {
            throw new IllegalArgumentException("Chức vụ mới không được để trống");
        }

        Nhanvien nv = timTheoMa(maNV);

        if (nv == null) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên");
        }

        nv.setChucVu(chucVuMoi);
    }
    // Xóa nhân viên theo mã
    public void xoa(String maNV) {

        if (maNV == null || maNV.trim().isEmpty()) {
            throw new IllegalArgumentException("Mã nhân viên không được để trống");
        }

        Nhanvien nv = timTheoMa(maNV);

        if (nv == null) {
            throw new IllegalArgumentException("Không tìm thấy nhân viên");
        }

        danhSach.remove(nv);
    }

    // Lấy toàn bộ danh sách nhân viên
    public List<Nhanvien> getDanhSach() {
        return danhSach;
    }
}