package com.example.demo2.Bai2.NhanVien1.SuaNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaTenNhanVienTheoMaTest {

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

    // TC1: Sửa tên nhân viên thành công
    @Test
    void TC1_SuaTenNhanVienThanhCong() {
        service.suaTen("NV001", "Nguyen Van E");

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals("Nguyen Van E", nv.getTen());
    }

    // TC2: Kiểm tra các thông tin khác không bị thay đổi
    @Test
    void TC2_SuaTenKhongThayDoiThongTinKhac() {
        service.suaTen("NV001", "Nguyen Van E");

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals(25, nv.getTuoi());
        assertEquals(10000, nv.getLuong());
        assertEquals("IT", nv.getPhongBan());
        assertEquals("Dev", nv.getChucVu());
    }

    // TC3: Sửa tên một nhân viên không ảnh hưởng nhân viên khác
    @Test
    void TC3_SuaTenKhongAnhHuongNhanVienKhac() {
        service.suaTen("NV001", "Nguyen Van E");

        Nhanvien nv = service.timTheoMa("NV002");

        assertEquals("Tran Van B", nv.getTen());
    }

    // TC4: Sửa tên nhân viên không tồn tại
    @Test
    void TC4_SuaTenNhanVienKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaTen("NV999", "Nguyen Van E");
        });
    }

    // TC5: Kiểm tra tên mới bị để trống
    @Test
    void TC5_SuaTenMoiBiRong() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaTen("NV001", "");
        });
    }
}