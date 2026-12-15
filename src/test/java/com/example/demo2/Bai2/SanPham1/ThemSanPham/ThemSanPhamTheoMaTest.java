package com.example.demo2.Bai2.SanPham1.ThemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemSanPhamTheoMaTest {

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

    // TC1: Them san pham thanh cong
    @Test
    void testThemSanPhamThanhCong() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", 15,
                12000000, "May tinh", "Asus"
        );

        service.them(sp);

        assertEquals(3, service.getDanhSach().size());
        assertNotNull(service.timTheoMa("SP003"));
    }

    // TC2: Them san pham co ma da ton tai
    @Test
    void testThemSanPhamTrungMa() {
        Sanpham sp = new Sanpham(
                "SP001", "Laptop HP", 5,
                13000000, "May tinh", "HP"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(sp);
        });
    }

    // TC3: Them san pham co ma khac
    @Test
    void testThemSanPhamMaKhac() {
        Sanpham sp = new Sanpham(
                "SP003", "Chuột Logitech", 30,
                500000, "Phu kien", "Logitech"
        );

        service.them(sp);

        assertEquals(3, service.getDanhSach().size());
    }

    // TC4: Kiem tra ma san pham duoc luu chinh xac
    @Test
    void testKiemTraMaSanPham() {
        Sanpham sp = new Sanpham(
                "SP003", "Ban phim", 12,
                700000, "Phu kien", "Logitech"
        );

        service.them(sp);

        Sanpham ketQua = service.timTheoMa("SP003");

        assertNotNull(ketQua);
        assertEquals("SP003", ketQua.getMaSP());
    }

    // TC5: Validate ma san pham null hoac rong
    @Test
    void testMaSanPhamKhongHopLe() {
        Sanpham sp = new Sanpham(
                "", "Laptop Asus", 15,
                12000000, "May tinh", "Asus"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(sp);
        });
    }
}