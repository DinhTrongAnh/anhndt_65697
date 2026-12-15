package com.example.demo2.Bai2.NhanVien1.ThemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemNhanVienTheoTuoiTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    // TC1: Thêm nhân viên với tuổi hợp lệ
    @Test
    void testThemNhanVienTuoiHopLe() {
        Nhanvien nv = new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        service.them(nv);

        assertEquals(25, service.timTheoMa("NV001").getTuoi());
    }

    // TC2: Thêm nhân viên ở tuổi thấp nhất
    @Test
    void testThemNhanVienTuoiToiThieu() {
        Nhanvien nv = new Nhanvien(
                "NV002", "Nguyen Van B", 18, 10000000,
                "Nhan Su", "Nhan Vien"
        );

        service.them(nv);

        assertEquals(18, service.timTheoMa("NV002").getTuoi());
    }

    // TC3: Thêm nhân viên ở tuổi cao nhất
    @Test
    void testThemNhanVienTuoiToiDa() {
        Nhanvien nv = new Nhanvien(
                "NV003", "Nguyen Van C", 60, 15000000,
                "IT", "Truong Nhom"
        );

        service.them(nv);

        assertEquals(60, service.timTheoMa("NV003").getTuoi());
    }

    // TC4: Thêm nhiều nhân viên có độ tuổi khác nhau
    @Test
    void testThemNhieuNhanVienKhacTuoi() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 20, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Nguyen Van B", 30, 12000000,
                "Nhan Su", "Truong Phong"
        ));

        service.them(new Nhanvien(
                "NV003", "Nguyen Van C", 45, 15000000,
                "IT", "Truong Nhom"
        ));

        assertEquals(3, service.getDanhSach().size());
    }

    // TC5: Validate tuổi nhân viên không hợp lệ
    @Test
    void testValidateTuoiNhanVienKhongHopLe() {
        Nhanvien nv = new Nhanvien(
                "NV004", "Nguyen Van D", 17, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(nv);
        });
    }
}