package com.example.demo2.Bai2.SanPham1.TimKiemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSanPhamTheoKhoangSoLuongTest {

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

        service.them(new Sanpham(
                "SP004", "Laptop Asus", 15,
                12000000, "May tinh", "Asus"
        ));
    }

    // TC1: Tim san pham theo khoang so luong tu 10 den 20
    @Test
    void testTimSanPhamTu10Den20() {
        List<Sanpham> ketQua =
                service.timTheoKhoangSoLuong(10, 20);

        assertEquals(3, ketQua.size());
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP001")
        ));
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP002")
        ));
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP004")
        ));
    }

    // TC2: Tim san pham theo khoang so luong tu 25 den 35
    @Test
    void testTimSanPhamTu25Den35() {
        List<Sanpham> ketQua =
                service.timTheoKhoangSoLuong(25, 35);

        assertEquals(1, ketQua.size());
        assertEquals("SP003", ketQua.get(0).getMaSP());
    }

    // TC3: Kiem tra san pham nam dung tai gia tri bien
    @Test
    void testTimSanPhamDungTaiGiaTriBien() {
        List<Sanpham> ketQua =
                service.timTheoKhoangSoLuong(30, 30);

        assertEquals(1, ketQua.size());
        assertEquals("SP003", ketQua.get(0).getMaSP());
    }

    // TC4: Khoang so luong khong co san pham
    @Test
    void testTimSanPhamKhongTonTaiTrongKhoangSoLuong() {
        List<Sanpham> ketQua =
                service.timTheoKhoangSoLuong(40, 50);

        assertTrue(ketQua.isEmpty());
    }

    // TC5: Validate khoang so luong khong hop le
    @Test
    void testKhoangSoLuongKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoKhoangSoLuong(-5, 20);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoKhoangSoLuong(30, 10);
        });
    }
}