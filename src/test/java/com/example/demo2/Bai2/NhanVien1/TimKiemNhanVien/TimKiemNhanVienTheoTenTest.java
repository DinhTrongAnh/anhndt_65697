package com.example.demo2.Bai2.NhanVien1.TimKiemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemNhanVienTheoTenTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();

        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000,
                "IT", "Dev"));

        service.them(new Nhanvien(
                "NV002", "Tran Van B", 30, 12000,
                "HR", "Manager"));

        service.them(new Nhanvien(
                "NV003", "Nguyen Van A", 28, 15000,
                "IT", "Tester"));

        service.them(new Nhanvien(
                "NV004", "Le Van C", 26, 11000,
                "Marketing", "Staff"));
    }

    // TC1: Tìm nhân viên theo tên có 2 kết quả
    @Test
    void TC1_TimTheoTenCoHaiKetQua() {
        List<Nhanvien> ketQua = service.timTheoTen("Nguyen Van A");

        assertEquals(2, ketQua.size());
        assertEquals("NV001", ketQua.get(0).getMaNV());
        assertEquals("NV003", ketQua.get(1).getMaNV());
    }

    // TC2: Tìm nhân viên theo tên có 1 kết quả
    @Test
    void TC2_TimTheoTenCoMotKetQua() {
        List<Nhanvien> ketQua = service.timTheoTen("Tran Van B");

        assertEquals(1, ketQua.size());
        assertEquals("NV002", ketQua.get(0).getMaNV());
    }

    // TC3: Tìm kiếm không phân biệt chữ hoa chữ thường
    @Test
    void TC3_TimTheoTenKhongPhanBietHoaThuong() {
        List<Nhanvien> ketQua = service.timTheoTen("nguyen van a");

        assertEquals(2, ketQua.size());
    }

    // TC4: Tìm tên không tồn tại
    @Test
    void TC4_TimTheoTenKhongTonTai() {
        List<Nhanvien> ketQua = service.timTheoTen("Pham Van D");

        assertNotNull(ketQua);
        assertTrue(ketQua.isEmpty());
    }

    // TC5: Kiểm tra tên tìm kiếm bị để trống
    @Test
    void TC5_TimTheoTenRong() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoTen("");
        });
    }
}