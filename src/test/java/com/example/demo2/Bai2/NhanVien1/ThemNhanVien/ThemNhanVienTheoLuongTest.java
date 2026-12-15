package com.example.demo2.Bai2.NhanVien1.ThemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemNhanVienTheoLuongTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    // TC1: Thêm nhân viên với mức lương hợp lệ
    @Test
    void testThemNhanVienLuongHopLe() {
        Nhanvien nv = new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        service.them(nv);

        assertEquals(10000000f,
                service.timTheoMa("NV001").getLuong());
    }

    // TC2: Thêm nhân viên có mức lương bằng 0
    @Test
    void testThemNhanVienLuongBangKhong() {
        Nhanvien nv = new Nhanvien(
                "NV002", "Nguyen Van B", 26, 0,
                "Nhan Su", "Nhan Vien"
        );

        service.them(nv);

        assertEquals(0f,
                service.timTheoMa("NV002").getLuong());
    }

    // TC3: Thêm nhân viên có mức lương cao
    @Test
    void testThemNhanVienLuongCao() {
        Nhanvien nv = new Nhanvien(
                "NV003", "Nguyen Van C", 30, 50000000,
                "IT", "Giam Doc"
        );

        service.them(nv);

        assertEquals(50000000f,
                service.timTheoMa("NV003").getLuong());
    }

    // TC4: Thêm nhiều nhân viên với mức lương khác nhau
    @Test
    void testThemNhieuNhanVienKhacLuong() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Nguyen Van B", 26, 15000000,
                "Nhan Su", "Truong Phong"
        ));

        service.them(new Nhanvien(
                "NV003", "Nguyen Van C", 30, 20000000,
                "IT", "Truong Nhom"
        ));

        assertEquals(3, service.getDanhSach().size());
    }

    // TC5: Validate mức lương âm
    @Test
    void testValidateLuongAm() {
        Nhanvien nv = new Nhanvien(
                "NV004", "Nguyen Van D", 25, -1000000,
                "Ke Toan", "Nhan Vien"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(nv);
        });
    }
}