package com.example.demo2.Bai2.SanPham1.SuaSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaTenSanPhamTheoMaTest {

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

    // TC1: Sua ten san pham SP001
    @Test
    void testSuaTenSanPhamThanhCong() {
        service.suaTen("SP001", "Laptop HP");

        Sanpham sp = service.timTheoMa("SP001");

        assertEquals("Laptop HP", sp.getTenSP());
    }

    // TC2: Sua ten san pham SP002
    @Test
    void testSuaTenSanPhamSP002() {
        service.suaTen("SP002", "Dien thoai iPhone");

        Sanpham sp = service.timTheoMa("SP002");

        assertEquals("Dien thoai iPhone", sp.getTenSP());
    }

    // TC3: Kiem tra ma san pham khong thay doi
    @Test
    void testSuaTenKhongThayDoiMaSanPham() {
        service.suaTen("SP001", "Laptop HP");

        Sanpham sp = service.timTheoMa("SP001");

        assertEquals("SP001", sp.getMaSP());
        assertEquals("Laptop HP", sp.getTenSP());
    }

    // TC4: Sua ten san pham khong ton tai
    @Test
    void testSuaTenSanPhamKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaTen("SP999", "Laptop HP");
        });
    }

    // TC5: Validate ten moi null hoac rong
    @Test
    void testSuaTenSanPhamVoiTenMoiKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaTen("SP001", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.suaTen("SP001", "");
        });
    }
}