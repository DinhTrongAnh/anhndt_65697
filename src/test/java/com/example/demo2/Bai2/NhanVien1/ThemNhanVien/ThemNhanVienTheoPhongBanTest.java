package com.example.demo2.Bai2.NhanVien1.ThemNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemNhanVienTheoPhongBanTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();
    }

    // TC1: Thêm nhân viên với phòng ban hợp lệ
    @Test
    void testThemNhanVienPhongBanHopLe() {
        Nhanvien nv = new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        );

        service.them(nv);

        assertNotNull(service.timTheoMa("NV001"));
    }

    // TC2: Kiểm tra phòng ban sau khi thêm
    @Test
    void testKiemTraPhongBanSauKhiThem() {
        Nhanvien nv = new Nhanvien(
                "NV002", "Nguyen Van B", 26, 12000000,
                "Nhan Su", "Truong Phong"
        );

        service.them(nv);

        assertEquals("Nhan Su",
                service.timTheoMa("NV002").getPhongBan());
    }

    // TC3: Thêm nhiều nhân viên thuộc các phòng ban khác nhau
    @Test
    void testThemNhieuNhanVienKhacPhongBan() {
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

        assertEquals("Ke Toan",
                service.timTheoMa("NV001").getPhongBan());

        assertEquals("Nhan Su",
                service.timTheoMa("NV002").getPhongBan());

        assertEquals("IT",
                service.timTheoMa("NV003").getPhongBan());
    }

    // TC4: Cho phép nhiều nhân viên cùng phòng ban
    @Test
    void testThemNhanVienCungPhongBan() {
        service.them(new Nhanvien(
                "NV001", "Nguyen Van A", 25, 10000000,
                "Ke Toan", "Nhan Vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Nguyen Van B", 26, 12000000,
                "Ke Toan", "Truong Phong"
        ));

        assertEquals(2, service.getDanhSach().size());
    }

    // TC5: Validate phòng ban bị bỏ trống
    @Test
    void testValidatePhongBanTrong() {
        Nhanvien nv = new Nhanvien(
                "NV003", "Nguyen Van C", 27, 15000000,
                "", "Nhan Vien"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(nv);
        });
    }
}