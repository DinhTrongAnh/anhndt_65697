package com.example.demo2.Bai2.SanPham1.XoaSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class XoaSanPhamTheoMaTest {

    private SanPhamService service;

    @BeforeEach
    void setUp() {
        service = new SanPhamService();

        service.them(new Sanpham(
                "SP001", "Laptop Dell", 10,
                15000000, "May tinh", "Dell"
        ));

        service.them(new Sanpham(
                "SP002", "Dien thoai Samsung", 20,
                8000000, "Dien thoai", "Samsung"
        ));

        service.them(new Sanpham(
                "SP003", "Chuot Logitech", 30,
                500000, "Phu kien", "Logitech"
        ));
    }

    // TC1: Xoa san pham thanh cong
    @Test
    void testXoaSanPhamThanhCong() {
        service.xoa("SP001");

        assertEquals(2, service.getDanhSach().size());
    }

    // TC2: Kiem tra san pham da bi xoa
    @Test
    void testKiemTraSanPhamDaXoa() {
        service.xoa("SP001");

        assertNull(service.timTheoMa("SP001"));
    }

    // TC3: Chi xoa san pham duoc yeu cau
    @Test
    void testChiXoaSanPhamDuocChon() {
        service.xoa("SP002");

        assertNull(service.timTheoMa("SP002"));

        assertNotNull(service.timTheoMa("SP001"));
        assertNotNull(service.timTheoMa("SP003"));
    }

    // TC4: Kiem tra so luong sau khi xoa
    @Test
    void testSoLuongSanPhamSauKhiXoa() {
        int soLuongBanDau = service.getDanhSach().size();

        service.xoa("SP003");

        assertEquals(soLuongBanDau - 1,
                service.getDanhSach().size());
    }

    // TC5: Xoa san pham khong ton tai
    @Test
    void testXoaSanPhamKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.xoa("SP999");
        });

        assertEquals(3, service.getDanhSach().size());
    }
}