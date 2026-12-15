package com.example.demo2.Bai2.SanPham1.SuaSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaDanhMucSanPhamTheoMaTest {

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

    // TC1: Sua danh muc SP001 thanh Dien tu
    @Test
    void testSuaDanhMucSanPhamThanhCong() {
        service.suaDanhMuc("SP001", "Dien tu");

        Sanpham sp = service.timTheoMa("SP001");

        assertEquals("Dien tu", sp.getDanhMuc());
    }

    // TC2: Sua danh muc SP002 thanh Phu kien
    @Test
    void testSuaDanhMucSanPhamSP002() {
        service.suaDanhMuc("SP002", "Phu kien");

        Sanpham sp = service.timTheoMa("SP002");

        assertEquals("Phu kien", sp.getDanhMuc());
    }

    // TC3: Sua danh muc SP001 thanh May tinh
    @Test
    void testSuaDanhMucSanPhamMayTinh() {
        service.suaDanhMuc("SP001", "May tinh");

        Sanpham sp = service.timTheoMa("SP001");

        assertEquals("May tinh", sp.getDanhMuc());
    }

    // TC4: Sua danh muc san pham khong ton tai
    @Test
    void testSuaDanhMucSanPhamKhongTonTai() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaDanhMuc("SP999", "Dien tu");
        });
    }

    // TC5: Validate danh muc moi null hoac rong
    @Test
    void testSuaDanhMucSanPhamVoiDanhMucKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.suaDanhMuc("SP001", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.suaDanhMuc("SP001", "");
        });
    }
}