package com.example.demo2.Bai2.SanPham1.ThemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemSanPhamTheoSoLuongTest {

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

    // TC1: Them san pham co so luong lon hon 0
    @Test
    void testThemSanPhamSoLuongLonHon0() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", 15,
                12000000, "May tinh", "Asus"
        );

        service.them(sp);

        assertEquals(3, service.getDanhSach().size());
        assertEquals(15, service.timTheoMa("SP003").getSoLuong());
    }

    // TC2: Them san pham co so luong bang 0
    @Test
    void testThemSanPhamSoLuongBang0() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop HP", 0,
                10000000, "May tinh", "HP"
        );

        service.them(sp);

        assertNotNull(service.timTheoMa("SP003"));
        assertEquals(0, service.timTheoMa("SP003").getSoLuong());
    }

    // TC3: Them san pham co so luong lon
    @Test
    void testThemSanPhamSoLuongLon() {
        Sanpham sp = new Sanpham(
                "SP003", "Chuot Logitech", 10000,
                500000, "Phu kien", "Logitech"
        );

        service.them(sp);

        assertEquals(10000, service.timTheoMa("SP003").getSoLuong());
    }

    // TC4: Kiem tra so luong duoc luu chinh xac
    @Test
    void testKiemTraSoLuongSanPham() {
        Sanpham sp = new Sanpham(
                "SP003", "Ban phim", 50,
                700000, "Phu kien", "Logitech"
        );

        service.them(sp);

        Sanpham ketQua = service.timTheoMa("SP003");

        assertNotNull(ketQua);
        assertEquals(50, ketQua.getSoLuong());
    }

    // TC5: Validate so luong am
    @Test
    void testSoLuongSanPhamKhongHopLe() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", -5,
                12000000, "May tinh", "Asus"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(sp);
        });
    }
}