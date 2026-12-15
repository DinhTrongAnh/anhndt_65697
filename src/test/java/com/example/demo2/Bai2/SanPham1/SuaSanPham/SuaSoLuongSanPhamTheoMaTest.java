package com.example.demo2.Bai2.SanPham1.SuaSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaSoLuongSanPhamTheoMaTest {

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

    // TC1: Sua so luong SP001 thanh 50
    @Test
    void testSuaSoLuongSanPhamThanhCong() {
        service.suaSoLuong("SP001", 50);

        Sanpham sp = service.timTheoMa("SP001");

        assertEquals(50, sp.getSoLuong());
    }

    // TC2: Sua so luong SP002 thanh 100
    @Test
    void testSuaSoLuongSanPhamSP002() {
        service.suaSoLuong("SP002", 100);

        Sanpham sp = service.timTheoMa("SP002");

        assertEquals(100, sp.getSoLuong());
    }

    // TC3: Sua so luong san pham thanh 0
    @Test
    void testSuaSoLuongSanPhamBang0() {
        service.suaSoLuong("SP001", 0);

        Sanpham sp = service.timTheoMa("SP001");

        assertEquals(0, sp.getSoLuong());
    }

    // TC4: Sua so luong san pham khong ton tai
    @Test
    void testSuaSoLuongSanPhamKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaSoLuong("SP999", 50);
        });
    }

    // TC5: Validate so luong am
    @Test
    void testSuaSoLuongSanPhamVoiSoLuongAm() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaSoLuong("SP001", -10);
        });
    }
}