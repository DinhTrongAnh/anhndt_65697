package com.example.demo2.Bai2.SanPham1.TimKiemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSanPhamTheoThuongHieuTest {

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
                "SP004", "Laptop Dell", 15,
                12000000, "May tinh", "Dell"
        ));
    }

    // TC1: Tim san pham theo thuong hieu Dell
    @Test
    void testTimSanPhamTheoThuongHieuDell() {
        List<Sanpham> ketQua = service.timTheoThuongHieu("Dell");

        assertEquals(2, ketQua.size());
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP001")
        ));
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP004")
        ));
    }

    // TC2: Tim san pham theo thuong hieu Samsung
    @Test
    void testTimSanPhamTheoThuongHieuSamsung() {
        List<Sanpham> ketQua = service.timTheoThuongHieu("Samsung");

        assertEquals(1, ketQua.size());
        assertEquals("SP002", ketQua.get(0).getMaSP());
    }

    // TC3: Tim kiem khong phan biet chu hoa chu thuong
    @Test
    void testTimSanPhamKhongPhanBietHoaThuong() {
        List<Sanpham> ketQua = service.timTheoThuongHieu("DELL");

        assertEquals(2, ketQua.size());
    }

    // TC4: Tim thuong hieu khong ton tai
    @Test
    void testTimThuongHieuKhongTonTai() {
        List<Sanpham> ketQua = service.timTheoThuongHieu("Apple");

        assertTrue(ketQua.isEmpty());
    }

    // TC5: Validate thuong hieu null
    @Test
    void testTimSanPhamVoiThuongHieuNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoThuongHieu(null);
        });
    }
}