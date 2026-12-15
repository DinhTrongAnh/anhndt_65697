package com.example.demo2.Bai2.SanPham1.ThemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemSanPhamTheoThuongHieuTest {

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

    // TC1: Them san pham co thuong hieu Dell
    @Test
    void testThemSanPhamThuongHieuDell() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Dell XPS", 15,
                25000000, "May tinh", "Dell"
        );

        service.them(sp);

        assertEquals(3, service.getDanhSach().size());
        assertEquals("Dell",
                service.timTheoMa("SP003").getThuongHieu());
    }

    // TC2: Them san pham co thuong hieu Samsung
    @Test
    void testThemSanPhamThuongHieuSamsung() {
        Sanpham sp = new Sanpham(
                "SP003", "Galaxy S24", 10,
                20000000, "Dien thoai", "Samsung"
        );

        service.them(sp);

        assertNotNull(service.timTheoMa("SP003"));
        assertEquals("Samsung",
                service.timTheoMa("SP003").getThuongHieu());
    }

    // TC3: Them san pham co thuong hieu chua ton tai
    @Test
    void testThemSanPhamThuongHieuMoi() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Acer", 8,
                13000000, "May tinh", "Acer"
        );

        service.them(sp);

        assertNotNull(service.timTheoMa("SP003"));
        assertEquals("Acer",
                service.timTheoMa("SP003").getThuongHieu());
    }

    // TC4: Kiem tra thuong hieu duoc luu chinh xac
    @Test
    void testKiemTraThuongHieuSanPham() {
        Sanpham sp = new Sanpham(
                "SP003", "Chuot khong day", 20,
                500000, "Phu kien", "Logitech"
        );

        service.them(sp);

        Sanpham ketQua = service.timTheoMa("SP003");

        assertNotNull(ketQua);
        assertEquals("Logitech", ketQua.getThuongHieu());
    }

    // TC5: Validate thuong hieu rong
    @Test
    void testThuongHieuSanPhamKhongHopLe() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", 15,
                12000000, "May tinh", ""
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(sp);
        });
    }
}