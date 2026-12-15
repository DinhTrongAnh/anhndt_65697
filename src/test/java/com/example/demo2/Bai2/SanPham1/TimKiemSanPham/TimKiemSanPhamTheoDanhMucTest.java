package com.example.demo2.Bai2.SanPham1.TimKiemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSanPhamTheoDanhMucTest {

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

    // TC1: Tim san pham theo danh muc May tinh
    @Test
    void testTimSanPhamTheoDanhMucMayTinh() {
        List<Sanpham> ketQua = service.timTheoDanhMuc("May tinh");

        assertEquals(2, ketQua.size());
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP001")
        ));
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP004")
        ));
    }

    // TC2: Tim san pham theo danh muc Dien thoai
    @Test
    void testTimSanPhamTheoDanhMucDienThoai() {
        List<Sanpham> ketQua = service.timTheoDanhMuc("Dien thoai");

        assertEquals(1, ketQua.size());
        assertEquals("SP002", ketQua.get(0).getMaSP());
    }

    // TC3: Tim kiem khong phan biet chu hoa chu thuong
    @Test
    void testTimSanPhamKhongPhanBietHoaThuong() {
        List<Sanpham> ketQua = service.timTheoDanhMuc("MAY TINH");

        assertEquals(2, ketQua.size());
    }

    // TC4: Tim danh muc khong ton tai
    @Test
    void testTimDanhMucKhongTonTai() {
        List<Sanpham> ketQua = service.timTheoDanhMuc("Do gia dung");

        assertTrue(ketQua.isEmpty());
    }

    // TC5: Validate danh muc null
    @Test
    void testTimSanPhamVoiDanhMucNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoDanhMuc(null);
        });
    }
}