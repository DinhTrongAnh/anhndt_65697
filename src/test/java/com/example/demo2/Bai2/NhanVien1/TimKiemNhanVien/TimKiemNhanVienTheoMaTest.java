package com.example.demo2.Bai2.NhanVien1.TimKiemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemNhanVienTheoMaTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();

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
    }

    // TC1: Tìm kiếm nhân viên theo mã thành công
    @Test
    void testTimNhanVienTheoMaThanhCong() {
        Nhanvien kq = service.timTheoMa("NV001");

        assertNotNull(kq);
        assertEquals("NV001", kq.getMaNV());
    }

    // TC2: Kiểm tra thông tin nhân viên tìm được
    @Test
    void testKiemTraThongTinNhanVien() {
        Nhanvien kq = service.timTheoMa("NV002");

        assertEquals("Tran Van B", kq.getTen());
        assertEquals(30, kq.getTuoi());
        assertEquals(15000000f, kq.getLuong());
    }

    // TC3: Tìm kiếm nhân viên trong danh sách nhiều nhân viên
    @Test
    void testTimNhanVienTrongDanhSachNhieuNhanVien() {
        Nhanvien kq = service.timTheoMa("NV003");

        assertNotNull(kq);
        assertEquals("Le Van C", kq.getTen());
    }

    // TC4: Tìm kiếm mã nhân viên không tồn tại
    @Test
    void testTimNhanVienKhongTonTai() {
        Nhanvien kq = service.timTheoMa("NV999");

        assertNull(kq);
    }

    // TC5: Validate mã nhân viên bị bỏ trống
    @Test
    void testValidateMaNhanVienTrong() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoMa("");
        });
    }
}