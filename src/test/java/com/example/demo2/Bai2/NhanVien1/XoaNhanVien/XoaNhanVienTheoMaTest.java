package com.example.demo2.Bai2.NhanVien1.XoaNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class XoaNhanVienTheoMaTest {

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

    // TC1: Xóa nhân viên thành công
    @Test
    void testXoaNhanVienThanhCong() {
        service.xoa("NV001");

        assertNull(service.timTheoMa("NV001"));
    }

    // TC2: Kiểm tra nhân viên đã bị xóa
    @Test
    void testKiemTraNhanVienDaXoa() {
        service.xoa("NV002");

        assertNull(service.timTheoMa("NV002"));
        assertNotNull(service.timTheoMa("NV001"));
        assertNotNull(service.timTheoMa("NV003"));
    }

    // TC3: Xóa một nhân viên trong danh sách nhiều nhân viên
    @Test
    void testXoaMotNhanVienTrongDanhSach() {
        service.xoa("NV002");

        assertNotNull(service.timTheoMa("NV001"));
        assertNotNull(service.timTheoMa("NV003"));
        assertNull(service.timTheoMa("NV002"));
    }

    // TC4: Kiểm tra số lượng nhân viên sau khi xóa
    @Test
    void testSoLuongNhanVienSauKhiXoa() {
        service.xoa("NV001");

        assertEquals(2, service.getDanhSach().size());
    }

    // TC5: Validate mã nhân viên không tồn tại
    @Test
    void testValidateMaNhanVienKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.xoa("NV999");
        });
    }
}