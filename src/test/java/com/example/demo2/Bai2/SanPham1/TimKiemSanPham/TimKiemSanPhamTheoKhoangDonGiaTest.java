package com.example.demo2.Bai2.SanPham1.TimKiemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSanPhamTheoKhoangDonGiaTest {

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

    // TC1: Tim san pham theo khoang gia 500000 den 8000000
    @Test
    void testTimSanPhamTheoKhoangGiaTu500000Den8000000() {
        List<Sanpham> ketQua =
                service.timTheoKhoangDonGia(500000, 8000000);

        assertEquals(2, ketQua.size());
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP002")
        ));
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP003")
        ));
    }

    // TC2: Tim san pham theo khoang gia 10000000 den 15000000
    @Test
    void testTimSanPhamTheoKhoangGiaTu10000000Den15000000() {
        List<Sanpham> ketQua =
                service.timTheoKhoangDonGia(10000000, 15000000);

        assertEquals(2, ketQua.size());
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP001")
        ));
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP004")
        ));
    }

    // TC3: Kiem tra san pham nam dung tai gia tri bien
    @Test
    void testTimSanPhamDungTaiGiaTriBien() {
        List<Sanpham> ketQua =
                service.timTheoKhoangDonGia(500000, 500000);

        assertEquals(1, ketQua.size());
        assertEquals("SP003", ketQua.get(0).getMaSP());
    }

    // TC4: Khoang gia khong co san pham
    @Test
    void testTimSanPhamKhongTonTaiTrongKhoangGia() {
        List<Sanpham> ketQua =
                service.timTheoKhoangDonGia(1000000, 2000000);

        assertTrue(ketQua.isEmpty());
    }

    // TC5: Validate khoang gia khong hop le
    @Test
    void testKhoangGiaKhongHopLe() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoKhoangDonGia(-500000, 8000000);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoKhoangDonGia(15000000, 500000);
        });
    }
}