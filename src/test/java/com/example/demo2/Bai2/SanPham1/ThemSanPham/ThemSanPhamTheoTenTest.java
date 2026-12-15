package com.example.demo2.Bai2.SanPham1.ThemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemSanPhamTheoTenTest {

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
    }

    // TC1: Them san pham co ten hop le
    @Test
    void testThemSanPhamTenHopLe() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", 15,
                12000000, "May tinh", "Asus"
        );

        service.them(sp);

        assertEquals(3, service.getDanhSach().size());
        assertEquals("Laptop Asus",
                service.timTheoMa("SP003").getTenSP());
    }

    // TC2: Them san pham co ten khac
    @Test
    void testThemSanPhamTenKhac() {
        Sanpham sp = new Sanpham(
                "SP003", "Ban phim Logitech", 10,
                700000, "Phu kien", "Logitech"
        );

        service.them(sp);

        assertNotNull(service.timTheoMa("SP003"));
        assertEquals("Ban phim Logitech",
                service.timTheoMa("SP003").getTenSP());
    }

    // TC3: Them san pham trung ten nhung khac ma
    @Test
    void testThemSanPhamTrungTen() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Dell", 5,
                14000000, "May tinh", "Dell"
        );

        service.them(sp);

        assertEquals(3, service.getDanhSach().size());
        assertNotNull(service.timTheoMa("SP003"));
    }

    // TC4: Kiem tra ten san pham duoc luu chinh xac
    @Test
    void testKiemTraTenSanPham() {
        Sanpham sp = new Sanpham(
                "SP003", "May tinh Lenovo", 8,
                11000000, "May tinh", "Lenovo"
        );

        service.them(sp);

        Sanpham ketQua = service.timTheoMa("SP003");

        assertEquals("May tinh Lenovo", ketQua.getTenSP());
    }

    // TC5: Validate ten san pham rong
    @Test
    void testTenSanPhamKhongHopLe() {
        Sanpham sp = new Sanpham(
                "SP003", "", 10,
                10000000, "May tinh", "Asus"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(sp);
        });
    }
}