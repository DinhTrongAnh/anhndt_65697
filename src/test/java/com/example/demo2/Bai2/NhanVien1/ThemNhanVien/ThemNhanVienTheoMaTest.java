package com.example.demo2.Bai2.NhanVien1.ThemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemNhanVienTheoMaTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    // TC1: Thêm nhân viên thành công
    @Test
    void testThemNhanVienThanhCong() {
        Nhanvien nv = new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        service.them(nv);

        assertEquals("NV001", service.timTheoMa("NV001").getMaNV());
    }

    // TC2: Kiểm tra thông tin mã nhân viên sau khi thêm
    @Test
    void testKiemTraMaNhanVienSauKhiThem() {
        Nhanvien nv = new Nhanvien(
                "NV002", "Nguyen Van B", 26, 12000000,
                "Nhan Su", "Truong Phong"
        );

        service.them(nv);

        assertNotNull(service.timTheoMa("NV002"));
        assertEquals("NV002", service.timTheoMa("NV002").getMaNV());
    }

    // TC3: Kiểm tra số lượng nhân viên sau khi thêm
    @Test
    void testSoLuongNhanVienSauKhiThem() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Nguyen Van B", 26, 12000000,
                "Nhan Su", "Truong Phong"
        ));

        assertEquals(2, service.getDanhSach().size());
    }

    // TC4: Thêm nhiều nhân viên với mã khác nhau
    @Test
    void testThemNhieuNhanVienKhacMa() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Nguyen Van B", 26, 12000000,
                "Nhan Su", "Truong Phong"
        ));

        service.them(new Nhanvien(
                "NV003", "Nguyen Van C", 27, 15000000,
                "IT", "Truong Nhom"
        ));

        assertNotNull(service.timTheoMa("NV001"));
        assertNotNull(service.timTheoMa("NV002"));
        assertNotNull(service.timTheoMa("NV003"));
    }

    // TC5: Validate mã nhân viên bị bỏ trống
    @Test
    void testValidateMaNhanVienTrong() {
        Nhanvien nv = new Nhanvien(
                "", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(nv);
        });
    }
}