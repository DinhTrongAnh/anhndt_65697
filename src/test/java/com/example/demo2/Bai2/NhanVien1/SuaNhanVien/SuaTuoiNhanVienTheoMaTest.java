package com.example.demo2.Bai2.NhanVien1.SuaNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaTuoiNhanVienTheoMaTest {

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

    // TC1: Sửa tuổi nhân viên thành công
    @Test
    void TC1_SuaTuoiNhanVienThanhCong() {
        service.suaTuoi("NV001", 35);

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals(35, nv.getTuoi());
    }

    // TC2: Kiểm tra các thông tin khác không bị thay đổi
    @Test
    void TC2_SuaTuoiKhongThayDoiThongTinKhac() {
        service.suaTuoi("NV001", 35);

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals("Nguyen Van A", nv.getTen());
        assertEquals(10000, nv.getLuong());
        assertEquals("IT", nv.getPhongBan());
        assertEquals("Dev", nv.getChucVu());
    }

    // TC3: Sửa tuổi không ảnh hưởng nhân viên khác
    @Test
    void TC3_SuaTuoiKhongAnhHuongNhanVienKhac() {
        service.suaTuoi("NV001", 35);

        Nhanvien nv = service.timTheoMa("NV002");

        assertEquals(30, nv.getTuoi());
    }

    // TC4: Sửa tuổi nhân viên không tồn tại
    @Test
    void TC4_SuaTuoiNhanVienKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaTuoi("NV999", 35);
        });
    }

    // TC5: Kiểm tra tuổi mới không hợp lệ
    @Test
    void TC5_SuaTuoiKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaTuoi("NV001", 15);
        });
    }
}