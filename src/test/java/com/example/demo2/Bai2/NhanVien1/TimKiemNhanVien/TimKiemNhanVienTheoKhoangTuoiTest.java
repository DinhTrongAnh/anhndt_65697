package com.example.demo2.Bai2.NhanVien1.TimKiemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemNhanVienTheoKhoangTuoiTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();

        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 20, 8000,
                "IT", "Dev"));

        service.them(new Nhanvien(
                "NV002", "Tran Van B", 25, 12000,
                "HR", "Manager"));

        service.them(new Nhanvien(
                "NV003", "Le Van C", 30, 15000,
                "IT", "Tester"));

        service.them(new Nhanvien(
                "NV004", "Pham Van D", 35, 18000,
                "Marketing", "Staff"));
    }

    // TC1: Tìm nhân viên trong khoảng tuổi có nhiều kết quả
    @Test
    void TC1_TimTheoKhoangTuoiCoNhieuKetQua() {
        List<Nhanvien> ketQua = service.timTheoKhoangTuoi(20, 30);

        assertEquals(3, ketQua.size());
        assertEquals("NV001", ketQua.get(0).getMaNV());
        assertEquals("NV002", ketQua.get(1).getMaNV());
        assertEquals("NV003", ketQua.get(2).getMaNV());
    }

    // TC2: Tìm nhân viên trong khoảng tuổi có một kết quả
    @Test
    void TC2_TimTheoKhoangTuoiCoMotKetQua() {
        List<Nhanvien> ketQua = service.timTheoKhoangTuoi(34, 36);

        assertEquals(1, ketQua.size());
        assertEquals("NV004", ketQua.get(0).getMaNV());
    }

    // TC3: Kiểm tra nhân viên có tuổi đúng bằng hai giá trị biên
    @Test
    void TC3_TimTheoKhoangTuoiDungGiaTriBien() {
        List<Nhanvien> ketQua = service.timTheoKhoangTuoi(20, 25);

        assertEquals(2, ketQua.size());
        assertEquals("NV001", ketQua.get(0).getMaNV());
        assertEquals("NV002", ketQua.get(1).getMaNV());
    }

    // TC4: Khoảng tuổi không có nhân viên phù hợp
    @Test
    void TC4_TimTheoKhoangTuoiKhongCoKetQua() {
        List<Nhanvien> ketQua = service.timTheoKhoangTuoi(40, 50);

        assertNotNull(ketQua);
        assertTrue(ketQua.isEmpty());
    }

    // TC5: Kiểm tra khoảng tuổi không hợp lệ
    @Test
    void TC5_TimTheoKhoangTuoiKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoKhoangTuoi(30, 20);
        });
    }
}