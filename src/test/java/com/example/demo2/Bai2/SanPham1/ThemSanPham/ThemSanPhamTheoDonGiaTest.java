package com.example.demo2.Bai2.SanPham1.ThemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemSanPhamTheoDonGiaTest {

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

    // TC1: Them san pham co don gia lon hon 0
    @Test
    void testThemSanPhamDonGiaLonHon0() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", 15,
                12000000, "May tinh", "Asus"
        );

        service.them(sp);

        assertEquals(3, service.getDanhSach().size());
        assertEquals(12000000, service.timTheoMa("SP003").getDonGia());
    }

    // TC2: Them san pham co don gia bang 0
    @Test
    void testThemSanPhamDonGiaBang0() {
        Sanpham sp = new Sanpham(
                "SP003", "Sach huong dan", 10,
                0, "Sach", "NXB Tre"
        );

        service.them(sp);

        assertNotNull(service.timTheoMa("SP003"));
        assertEquals(0, service.timTheoMa("SP003").getDonGia());
    }

    // TC3: Them san pham co don gia lon
    @Test
    void testThemSanPhamDonGiaLon() {
        Sanpham sp = new Sanpham(
                "SP003", "O to", 2,
                2500000000f, "Phuong tien", "Toyota"
        );

        service.them(sp);

        assertEquals(2500000000f,
                service.timTheoMa("SP003").getDonGia());
    }

    // TC4: Kiem tra don gia duoc luu chinh xac
    @Test
    void testKiemTraDonGiaSanPham() {
        Sanpham sp = new Sanpham(
                "SP003", "Chuot Logitech", 20,
                550000, "Phu kien", "Logitech"
        );

        service.them(sp);

        Sanpham ketQua = service.timTheoMa("SP003");

        assertNotNull(ketQua);
        assertEquals(550000, ketQua.getDonGia());
    }

    // TC5: Validate don gia am
    @Test
    void testDonGiaSanPhamKhongHopLe() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", 15,
                -12000000, "May tinh", "Asus"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(sp);
        });
    }
}