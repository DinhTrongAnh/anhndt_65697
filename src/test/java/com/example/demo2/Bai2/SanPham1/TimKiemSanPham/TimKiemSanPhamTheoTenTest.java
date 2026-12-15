package com.example.demo2.Bai2.SanPham1.TimKiemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSanPhamTheoTenTest {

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

    // TC1: Tim san pham theo ten chinh xac
    @Test
    void testTimSanPhamTheoTenChinhXac() {
        List<Sanpham> ketQua = service.timTheoTen("Laptop Dell");

        assertEquals(1, ketQua.size());
        assertEquals("SP001", ketQua.get(0).getMaSP());
    }

    // TC2: Tim san pham theo mot phan ten
    @Test
    void testTimSanPhamTheoMotPhanTen() {
        List<Sanpham> ketQua = service.timTheoTen("Laptop");

        assertEquals(2, ketQua.size());
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP001")
        ));
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP004")
        ));
    }

    // TC3: Tim kiem khong phan biet chu hoa chu thuong
    @Test
    void testTimSanPhamKhongPhanBietHoaThuong() {
        List<Sanpham> ketQua = service.timTheoTen("laptop dell");

        assertEquals(1, ketQua.size());
        assertEquals("SP001", ketQua.get(0).getMaSP());
    }

    // TC4: Tim ten san pham khong ton tai
    @Test
    void testTimSanPhamKhongTonTai() {
        List<Sanpham> ketQua = service.timTheoTen("May anh");

        assertTrue(ketQua.isEmpty());
    }

    // TC5: Validate ten san pham null
    @Test
    void testTimSanPhamVoiTenNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoTen(null);
        });
    }
}