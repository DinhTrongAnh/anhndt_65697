package com.example.demo2.Bai2.SanPham1.ThemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemSanPhamTheoDanhMucTest {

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

    // TC1: Them san pham co danh muc May tinh
    @Test
    void testThemSanPhamDanhMucMayTinh() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", 15,
                12000000, "May tinh", "Asus"
        );

        service.them(sp);

        assertEquals(3, service.getDanhSach().size());
        assertEquals("May tinh",
                service.timTheoMa("SP003").getDanhMuc());
    }

    // TC2: Them san pham co danh muc Dien thoai
    @Test
    void testThemSanPhamDanhMucDienThoai() {
        Sanpham sp = new Sanpham(
                "SP003", "Iphone 15", 10,
                20000000, "Dien thoai", "Apple"
        );

        service.them(sp);

        assertNotNull(service.timTheoMa("SP003"));
        assertEquals("Dien thoai",
                service.timTheoMa("SP003").getDanhMuc());
    }

    // TC3: Them san pham co danh muc chua ton tai
    @Test
    void testThemSanPhamDanhMucMoi() {
        Sanpham sp = new Sanpham(
                "SP003", "Dong ho thong minh", 5,
                3000000, "Thiet bi deo tay", "Xiaomi"
        );

        service.them(sp);

        assertNotNull(service.timTheoMa("SP003"));
        assertEquals("Thiet bi deo tay",
                service.timTheoMa("SP003").getDanhMuc());
    }

    // TC4: Kiem tra danh muc duoc luu chinh xac
    @Test
    void testKiemTraDanhMucSanPham() {
        Sanpham sp = new Sanpham(
                "SP003", "Chuot Logitech", 20,
                550000, "Phu kien", "Logitech"
        );

        service.them(sp);

        Sanpham ketQua = service.timTheoMa("SP003");

        assertNotNull(ketQua);
        assertEquals("Phu kien", ketQua.getDanhMuc());
    }

    // TC5: Validate danh muc rong
    @Test
    void testDanhMucSanPhamKhongHopLe() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", 15,
                12000000, "", "Asus"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(sp);
        });
    }
}