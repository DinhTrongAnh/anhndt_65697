package com.example.demo2.Bai2.NhanVien1.ThemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemNhanVienTheoChucVuTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    // TC1: Thêm nhân viên với chức vụ hợp lệ
    @Test
    void testThemNhanVienChucVuHopLe() {
        Nhanvien nv = new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        service.them(nv);

        assertNotNull(service.timTheoMa("NV001"));
    }

    // TC2: Kiểm tra chức vụ sau khi thêm
    @Test
    void testKiemTraChucVuSauKhiThem() {
        Nhanvien nv = new Nhanvien(
                "NV002", "Nguyen Van B", 26, 12000000,
                "Nhan Su", "Truong Phong"
        );

        service.them(nv);

        assertEquals("Truong Phong",
                service.timTheoMa("NV002").getChucVu());
    }

    // TC3: Thêm nhiều nhân viên có chức vụ khác nhau
    @Test
    void testThemNhieuNhanVienKhacChucVu() {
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
                "IT", "Giam Doc"
        ));

        assertEquals("Nhan Vien",
                service.timTheoMa("NV001").getChucVu());

        assertEquals("Truong Phong",
                service.timTheoMa("NV002").getChucVu());

        assertEquals("Giam Doc",
                service.timTheoMa("NV003").getChucVu());
    }

    // TC4: Cho phép nhiều nhân viên cùng chức vụ
    @Test
    void testThemNhanVienCungChucVu() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Nguyen Van B", 26, 12000000,
                "Nhan Su", "Nhan Vien"
        ));

        assertEquals(2, service.getDanhSach().size());
    }

    // TC5: Validate chức vụ bị bỏ trống
    @Test
    void testValidateChucVuTrong() {
        Nhanvien nv = new Nhanvien(
                "NV003", "Nguyen Van C", 27, 15000000,
                "IT", ""
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(nv);
        });
    }
}