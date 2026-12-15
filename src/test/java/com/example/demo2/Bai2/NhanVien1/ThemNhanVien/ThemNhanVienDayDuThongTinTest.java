package com.example.demo2.Bai2.NhanVien1.ThemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemNhanVienDayDuThongTinTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    // TC1: Thêm nhân viên đầy đủ thông tin hợp lệ
    @Test
    void testThemNhanVienDayDuThongTin() {
        Nhanvien nv = new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        service.them(nv);

        assertNotNull(service.timTheoMa("NV001"));
    }

    // TC2: Kiểm tra toàn bộ thông tin sau khi thêm
    @Test
    void testKiemTraToanBoThongTinNhanVien() {
        Nhanvien nv = new Nhanvien(
                "NV002", "Tran Van B", 30, 15000000,
                "Nhan Su", "Truong Phong"
        );

        service.them(nv);

        Nhanvien ketQua = service.timTheoMa("NV002");

        assertEquals("NV002", ketQua.getMaNV());
        assertEquals("Tran Van B", ketQua.getTen());
        assertEquals(30, ketQua.getTuoi());
        assertEquals(15000000f, ketQua.getLuong());
        assertEquals("Nhan Su", ketQua.getPhongBan());
        assertEquals("Truong Phong", ketQua.getChucVu());
    }

    // TC3: Thêm nhiều nhân viên với thông tin khác nhau
    @Test
    void testThemNhieuNhanVienDayDuThongTin() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Tran Van B", 30, 15000000,
                "Nhan Su", "Truong Phong"
        ));

        service.them(new Nhanvien(
                "NV003", "Le Van C", 35, 20000000,
                "IT", "Giam Doc"
        ));

        assertNotNull(service.timTheoMa("NV001"));
        assertNotNull(service.timTheoMa("NV002"));
        assertNotNull(service.timTheoMa("NV003"));
    }

    // TC4: Kiểm tra số lượng nhân viên sau khi thêm
    @Test
    void testSoLuongNhanVienSauKhiThem() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Tran Van B", 30, 15000000,
                "Nhan Su", "Truong Phong"
        ));

        assertEquals(2, service.getDanhSach().size());
    }

    // TC5: Validate khi thiếu thông tin bắt buộc
    @Test
    void testValidateThieuThongTinNhanVien() {
        Nhanvien nv = new Nhanvien(
                "NV004", "Nguyen Van D", 25, 10000000,
                "", "Nhan Vien"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(nv);
        });
    }
}