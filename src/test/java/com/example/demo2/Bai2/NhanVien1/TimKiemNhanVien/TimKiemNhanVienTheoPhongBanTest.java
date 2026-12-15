package com.example.demo2.Bai2.NhanVien1.TimKiemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemNhanVienTheoPhongBanTest {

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
                "NV003", "Le Van C", 28, 15000,
                "IT", "Tester"));

        service.them(new Nhanvien(
                "NV004", "Pham Van D", 26, 11000,
                "Marketing", "Staff"));
    }

    // TC1: Tìm phòng ban có 2 nhân viên
    @Test
    void TC1_TimTheoPhongBanCoHaiNhanVien() {
        List<Nhanvien> ketQua = service.timTheoPhongBan("IT");

        assertEquals(2, ketQua.size());
        assertEquals("NV001", ketQua.get(0).getMaNV());
        assertEquals("NV003", ketQua.get(1).getMaNV());
    }

    // TC2: Tìm phòng ban có 1 nhân viên
    @Test
    void TC2_TimTheoPhongBanCoMotNhanVien() {
        List<Nhanvien> ketQua = service.timTheoPhongBan("HR");

        assertEquals(1, ketQua.size());
        assertEquals("NV002", ketQua.get(0).getMaNV());
    }

    // TC3: Tìm kiếm không phân biệt chữ hoa chữ thường
    @Test
    void TC3_TimTheoPhongBanKhongPhanBietHoaThuong() {
        List<Nhanvien> ketQua = service.timTheoPhongBan("it");

        assertEquals(2, ketQua.size());
    }

    // TC4: Tìm phòng ban không tồn tại
    @Test
    void TC4_TimTheoPhongBanKhongTonTai() {
        List<Nhanvien> ketQua = service.timTheoPhongBan("KeToan");

        assertNotNull(ketQua);
        assertTrue(ketQua.isEmpty());
    }

    // TC5: Kiểm tra phòng ban tìm kiếm bị để trống
    @Test
    void TC5_TimTheoPhongBanRong() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoPhongBan("");
        });
    }
}