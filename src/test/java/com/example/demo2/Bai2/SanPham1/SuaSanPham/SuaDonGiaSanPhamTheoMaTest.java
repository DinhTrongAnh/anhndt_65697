package com.example.demo2.Bai2.SanPham1.SuaSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaDonGiaSanPhamTheoMaTest {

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

    // TC1: Sua don gia SP001 thanh 20000000
    @Test
    void testSuaDonGiaSanPhamThanhCong() {
        service.suaDonGia("SP001", 20000000);

        Sanpham sp = service.timTheoMa("SP001");

        assertEquals(20000000, sp.getDonGia());
    }

    // TC2: Sua don gia SP002 thanh 5000000
    @Test
    void testSuaDonGiaSanPhamSP002() {
        service.suaDonGia("SP002", 5000000);

        Sanpham sp = service.timTheoMa("SP002");

        assertEquals(5000000, sp.getDonGia());
    }

    // TC3: Sua don gia san pham thanh 0
    @Test
    void testSuaDonGiaSanPhamBang0() {
        service.suaDonGia("SP001", 0);

        Sanpham sp = service.timTheoMa("SP001");

        assertEquals(0, sp.getDonGia());
    }

    // TC4: Sua don gia san pham khong ton tai
    @Test
    void testSuaDonGiaSanPhamKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaDonGia("SP999", 20000000);
        });
    }

    // TC5: Validate don gia am
    @Test
    void testSuaDonGiaSanPhamVoiDonGiaAm() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaDonGia("SP001", -500000);
        });
    }
}