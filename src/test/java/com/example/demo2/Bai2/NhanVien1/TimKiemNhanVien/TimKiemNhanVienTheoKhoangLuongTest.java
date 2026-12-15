package com.example.demo2.Bai2.NhanVien1.TimKiemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemNhanVienTheoKhoangLuongTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();

        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 8000,
                "IT", "Dev"));

        service.them(new Nhanvien(
                "NV002", "Tran Van B", 30, 12000,
                "HR", "Manager"));

        service.them(new Nhanvien(
                "NV003", "Le Van C", 28, 15000,
                "IT", "Tester"));

        service.them(new Nhanvien(
                "NV004", "Pham Van D", 26, 18000,
                "Marketing", "Staff"));
    }

    // TC1: Tìm nhân viên trong khoảng lương có nhiều kết quả
    @Test
    void TC1_TimTheoKhoangLuongCoNhieuKetQua() {
        List<Nhanvien> ketQua = service.timTheoKhoangLuong(10000, 16000);

        assertEquals(2, ketQua.size());
        assertEquals("NV002", ketQua.get(0).getMaNV());
        assertEquals("NV003", ketQua.get(1).getMaNV());
    }

    // TC2: Tìm nhân viên trong khoảng lương có một kết quả
    @Test
    void TC2_TimTheoKhoangLuongCoMotKetQua() {
        List<Nhanvien> ketQua = service.timTheoKhoangLuong(7000, 9000);

        assertEquals(1, ketQua.size());
        assertEquals("NV001", ketQua.get(0).getMaNV());
    }

    // TC3: Kiểm tra nhân viên có lương đúng bằng hai giá trị biên
    @Test
    void TC3_TimTheoKhoangLuongDungGiaTriBien() {
        List<Nhanvien> ketQua = service.timTheoKhoangLuong(8000, 12000);

        assertEquals(2, ketQua.size());
        assertEquals("NV001", ketQua.get(0).getMaNV());
        assertEquals("NV002", ketQua.get(1).getMaNV());
    }

    // TC4: Khoảng lương không có nhân viên phù hợp
    @Test
    void TC4_TimTheoKhoangLuongKhongCoKetQua() {
        List<Nhanvien> ketQua = service.timTheoKhoangLuong(20000, 30000);

        assertNotNull(ketQua);
        assertTrue(ketQua.isEmpty());
    }

    // TC5: Kiểm tra khoảng lương không hợp lệ
    @Test
    void TC5_TimTheoKhoangLuongKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoKhoangLuong(15000, 10000);
        });
    }
}