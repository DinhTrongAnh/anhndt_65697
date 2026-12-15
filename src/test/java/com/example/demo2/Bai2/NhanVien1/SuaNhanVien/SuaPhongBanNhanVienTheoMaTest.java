package com.example.demo2.Bai2.NhanVien1.SuaNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaPhongBanNhanVienTheoMaTest {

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

    // TC1: Sửa phòng ban nhân viên thành công
    @Test
    void TC1_SuaPhongBanNhanVienThanhCong() {
        service.suaPhongBan("NV001", "HR");

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals("HR", nv.getPhongBan());
    }

    // TC2: Kiểm tra các thông tin khác không bị thay đổi
    @Test
    void TC2_SuaPhongBanKhongThayDoiThongTinKhac() {
        service.suaPhongBan("NV001", "HR");

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals("Nguyen Van A", nv.getTen());
        assertEquals(25, nv.getTuoi());
        assertEquals(10000, nv.getLuong());
        assertEquals("Dev", nv.getChucVu());
    }

    // TC3: Sửa phòng ban không ảnh hưởng nhân viên khác
    @Test
    void TC3_SuaPhongBanKhongAnhHuongNhanVienKhac() {
        service.suaPhongBan("NV001", "HR");

        Nhanvien nv = service.timTheoMa("NV002");

        assertEquals("HR", nv.getPhongBan());
        assertEquals("Tran Van B", nv.getTen());
    }

    // TC4: Sửa phòng ban nhân viên không tồn tại
    @Test
    void TC4_SuaPhongBanNhanVienKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaPhongBan("NV999", "HR");
        });
    }

    // TC5: Kiểm tra phòng ban mới bị để trống
    @Test
    void TC5_SuaPhongBanMoiBiRong() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaPhongBan("NV001", "");
        });
    }
}
