package com.example.demo2.Bai2.NhanVien1.TimKiemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemNhanVienTheoLuongTest {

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
                "NV003", "Le Van C", 28, 10000,
                "IT", "Tester"));

        service.them(new Nhanvien(
                "NV004", "Pham Van D", 26, 18000,
                "Marketing", "Staff"));
    }

    // TC1: Tìm mức lương có hai nhân viên
    @Test
    void TC1_TimTheoLuongCoHaiNhanVien() {
        List<Nhanvien> ketQua = service.timTheoLuong(10000);

        assertEquals(2, ketQua.size());
        assertEquals("NV001", ketQua.get(0).getMaNV());
        assertEquals("NV003", ketQua.get(1).getMaNV());
    }

    // TC2: Tìm mức lương có một nhân viên
    @Test
    void TC2_TimTheoLuongCoMotNhanVien() {
        List<Nhanvien> ketQua = service.timTheoLuong(12000);

        assertEquals(1, ketQua.size());
        assertEquals("NV002", ketQua.get(0).getMaNV());
    }

    // TC3: Tìm mức lương bằng 0
    @Test
    void TC3_TimTheoLuongBangKhong() {
        List<Nhanvien> ketQua = service.timTheoLuong(0);

        assertNotNull(ketQua);
        assertTrue(ketQua.isEmpty());
    }

    // TC4: Tìm mức lương không tồn tại
    @Test
    void TC4_TimTheoLuongKhongTonTai() {
        List<Nhanvien> ketQua = service.timTheoLuong(20000);

        assertNotNull(ketQua);
        assertTrue(ketQua.isEmpty());
    }

    // TC5: Tìm kiếm với mức lương âm
    @Test
    void TC5_TimTheoLuongAm() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoLuong(-1000);
        });
    }
}