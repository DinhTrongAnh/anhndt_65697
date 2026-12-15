package com.example.demo2.Bai2.SanPham1.SuaSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaThuongHieuSanPhamTheoMaTest {

    private SanPhamService service;

    @BeforeEach
    void setUp() {
        service = new SanPhamService();

        service.them(new Sanpham(
                "SP001", "Laptop", 10, 15000000,
                "May tinh", "Dell"
        ));

        service.them(new Sanpham(
                "SP002", "Dien thoai", 20, 8000000,
                "Dien thoai", "Samsung"
        ));

        service.them(new Sanpham(
                "SP003", "Chuot", 30, 500000,
                "Phu kien", "Logitech"
        ));
    }

    // TC1: Sua thuong hieu thanh cong
    @Test
    void testSuaThuongHieuThanhCong() {

        service.suaThuongHieu("SP001", "Apple");

        assertEquals("Apple",
                service.timTheoMa("SP001").getThuongHieu());
    }

    // TC2: Sua thuong hieu san pham khac
    @Test
    void testSuaThuongHieuSanPhamKhac() {

        service.suaThuongHieu("SP002", "Xiaomi");

        assertEquals("Xiaomi",
                service.timTheoMa("SP002").getThuongHieu());
    }

    // TC3: Chi sua thuong hieu, cac thong tin khac giu nguyen
    @Test
    void testChiSuaThuongHieu() {

        Sanpham sp = service.timTheoMa("SP001");

        service.suaThuongHieu("SP001", "Apple");

        assertEquals("SP001", sp.getMaSP());
        assertEquals("Laptop", sp.getTenSP());
        assertEquals(10, sp.getSoLuong());
        assertEquals(15000000, sp.getDonGia());
        assertEquals("May tinh", sp.getDanhMuc());
        assertEquals("Apple", sp.getThuongHieu());
    }

    // TC4: Ma san pham khong ton tai
    @Test
    void testSuaThuongHieuMaKhongTonTai() {

        assertThrows(IllegalArgumentException.class, () -> {
            service.suaThuongHieu("SP999", "Apple");
        });
    }

    // TC5: Thuong hieu moi khong hop le
    @Test
    void testSuaThuongHieuKhongHopLe() {

        assertThrows(IllegalArgumentException.class, () -> {
            service.suaThuongHieu("SP001", "");
        });
    }
}