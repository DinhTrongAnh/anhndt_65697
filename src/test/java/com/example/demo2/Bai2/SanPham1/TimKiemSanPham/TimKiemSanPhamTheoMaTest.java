package com.example.demo2.Bai2.SanPham1.TimKiemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSanPhamTheoMaTest {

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

    // TC1: Tim san pham theo ma SP001
    @Test
    void testTimSanPhamTheoMaThanhCong() {
        Sanpham sp = service.timTheoMa("SP001");

        assertNotNull(sp);
        assertEquals("SP001", sp.getMaSP());
    }

    // TC2: Kiem tra thong tin san pham tim duoc
    @Test
    void testKiemTraThongTinSanPham() {
        Sanpham sp = service.timTheoMa("SP001");

        assertNotNull(sp);
        assertEquals("Laptop Dell", sp.getTenSP());
        assertEquals(10, sp.getSoLuong());
        assertEquals(15000000, sp.getDonGia());
        assertEquals("May tinh", sp.getDanhMuc());
        assertEquals("Dell", sp.getThuongHieu());
    }

    // TC3: Tim san pham SP002
    @Test
    void testTimSanPhamSP002() {
        Sanpham sp = service.timTheoMa("SP002");

        assertNotNull(sp);
        assertEquals("SP002", sp.getMaSP());
        assertEquals("Dien thoai Samsung", sp.getTenSP());
    }

    // TC4: Tim ma san pham khong ton tai
    @Test
    void testTimSanPhamKhongTonTai() {
        Sanpham sp = service.timTheoMa("SP999");

        assertNull(sp);
    }

    // TC5: Validate ma san pham null
    @Test
    void testTimSanPhamVoiMaNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoMa(null);
        });
    }
}