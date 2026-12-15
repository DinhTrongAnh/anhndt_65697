package com.example.demo2.Bai2.SanPham1.SuaSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaToanBoThongTinSanPhamTheoMaTest {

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

    // TC1: Sua toan bo thong tin san pham
    @Test
    void testSuaToanBoThongTinThanhCong() {

        Sanpham spMoi = new Sanpham(
                "SP001", "MacBook", 15, 25000000,
                "May tinh", "Apple"
        );

        service.sua(spMoi);

        Sanpham ketQua = service.timTheoMa("SP001");

        assertEquals("MacBook", ketQua.getTenSP());
        assertEquals(15, ketQua.getSoLuong());
        assertEquals(25000000, ketQua.getDonGia());
        assertEquals("May tinh", ketQua.getDanhMuc());
        assertEquals("Apple", ketQua.getThuongHieu());
    }

    // TC2: Sua thong tin san pham khac
    @Test
    void testSuaSanPhamKhac() {

        Sanpham spMoi = new Sanpham(
                "SP002", "iPhone", 25, 20000000,
                "Dien thoai", "Apple"
        );

        service.sua(spMoi);

        Sanpham ketQua = service.timTheoMa("SP002");

        assertEquals("iPhone", ketQua.getTenSP());
        assertEquals(25, ketQua.getSoLuong());
        assertEquals(20000000, ketQua.getDonGia());
        assertEquals("Apple", ketQua.getThuongHieu());
    }

    // TC3: Ma san pham khong thay doi
    @Test
    void testSuaThongTinGiuNguyenMa() {

        Sanpham spMoi = new Sanpham(
                "SP001", "Laptop Gaming", 20, 30000000,
                "May tinh", "Asus"
        );

        service.sua(spMoi);

        Sanpham ketQua = service.timTheoMa("SP001");

        assertNotNull(ketQua);
        assertEquals("SP001", ketQua.getMaSP());
        assertEquals("Laptop Gaming", ketQua.getTenSP());
        assertEquals(20, ketQua.getSoLuong());
        assertEquals(30000000, ketQua.getDonGia());
        assertEquals("Asus", ketQua.getThuongHieu());
    }

    // TC4: Ma san pham khong ton tai
    @Test
    void testSuaSanPhamKhongTonTai() {

        Sanpham spMoi = new Sanpham(
                "SP999", "Laptop", 10, 15000000,
                "May tinh", "Dell"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(spMoi);
        });
    }

    // TC5: Ten san pham khong hop le
    @Test
    void testSuaSanPhamTenRong() {

        Sanpham spMoi = new Sanpham(
                "SP001", "", 10, 15000000,
                "May tinh", "Dell"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(spMoi);
        });
    }
}