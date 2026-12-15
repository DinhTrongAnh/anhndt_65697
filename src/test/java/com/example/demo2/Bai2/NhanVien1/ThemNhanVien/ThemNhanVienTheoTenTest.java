package com.example.demo2.Bai2.NhanVien1.ThemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemNhanVienTheoTenTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    // TC1: Thêm nhân viên với tên hợp lệ
    @Test
    void testThemNhanVienTenHopLe() {
        Nhanvien nv = new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        service.them(nv);

        assertNotNull(service.timTheoMa("NV001"));
    }

    // TC2: Kiểm tra tên nhân viên sau khi thêm
    @Test
    void testKiemTraTenNhanVienSauKhiThem() {
        Nhanvien nv = new Nhanvien(
                "NV002", "Tran Van B", 26, 12000000,
                "Nhan Su", "Truong Phong"
        );

        service.them(nv);

        assertEquals("Tran Van B",
                service.timTheoMa("NV002").getTen());
    }

    // TC3: Thêm nhiều nhân viên có tên khác nhau
    @Test
    void testThemNhieuNhanVienKhacTen() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Tran Van B", 26, 12000000,
                "Nhan Su", "Truong Phong"
        ));

        service.them(new Nhanvien(
                "NV003", "Le Van C", 27, 15000000,
                "IT", "Truong Nhom"
        ));

        assertEquals(3, service.getDanhSach().size());
    }

    // TC4: Cho phép nhân viên trùng tên nhưng khác mã
    @Test
    void testThemNhanVienTrungTenKhacMa() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Nguyen Van A", 26, 12000000,
                "Nhan Su", "Truong Phong"
        ));

        assertEquals(2, service.getDanhSach().size());

        assertEquals("Nguyen Van A",
                service.timTheoMa("NV001").getTen());

        assertEquals("Nguyen Van A",
                service.timTheoMa("NV002").getTen());
    }

    // TC5: Validate tên nhân viên bị bỏ trống
    @Test
    void testValidateTenNhanVienTrong() {
        Nhanvien nv = new Nhanvien(
                "NV001", "", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(nv);
        });
    }
}