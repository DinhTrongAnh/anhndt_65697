package com.example.demo2.Bai2.NhanVien1.SuaNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaLuongNhanVienTheoMaTest {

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
                "NV004", "Pham Van D", 26, 18000,
                "Marketing", "Staff"));
    }

    // TC1: Sửa lương nhân viên thành công
    @Test
    void TC1_SuaLuongNhanVienThanhCong() {
        service.suaLuong("NV001", 20000);

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals(20000, nv.getLuong());
    }

    // TC2: Kiểm tra các thông tin khác không bị thay đổi
    @Test
    void TC2_SuaLuongKhongThayDoiThongTinKhac() {
        service.suaLuong("NV001", 20000);

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals("Nguyen Van A", nv.getTen());
        assertEquals(25, nv.getTuoi());
        assertEquals("IT", nv.getPhongBan());
        assertEquals("Dev", nv.getChucVu());
    }

    // TC3: Sửa lương không ảnh hưởng nhân viên khác
    @Test
    void TC3_SuaLuongKhongAnhHuongNhanVienKhac() {
        service.suaLuong("NV001", 20000);

        Nhanvien nv = service.timTheoMa("NV002");

        assertEquals(12000, nv.getLuong());
    }

    // TC4: Sửa lương nhân viên không tồn tại
    @Test
    void TC4_SuaLuongNhanVienKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaLuong("NV999", 20000);
        });
    }

    // TC5: Kiểm tra lương mới không hợp lệ
    @Test
    void TC5_SuaLuongKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaLuong("NV001", -1000);
        });
    }
}