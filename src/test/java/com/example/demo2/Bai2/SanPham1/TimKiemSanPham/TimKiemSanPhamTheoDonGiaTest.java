package com.example.demo2.Bai2.SanPham1.TimKiemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSanPhamTheoDonGiaTest {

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
                15000000, "May tinh", "Asus"
        ));

        service.them(new Sanpham(
                "SP005", "Tai nghe", 5,
                0, "Phu kien", "Sony"
        ));
    }

    // TC1: Tim san pham theo don gia 15000000
    @Test
    void testTimSanPhamTheoDonGia15000000() {
        List<Sanpham> ketQua = service.timTheoDonGia(15000000);

        assertEquals(2, ketQua.size());
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP001")
        ));
        assertTrue(ketQua.stream().anyMatch(
                sp -> sp.getMaSP().equals("SP004")
        ));
    }

    // TC2: Tim san pham theo don gia 8000000
    @Test
    void testTimSanPhamTheoDonGia8000000() {
        List<Sanpham> ketQua = service.timTheoDonGia(8000000);

        assertEquals(1, ketQua.size());
        assertEquals("SP002", ketQua.get(0).getMaSP());
    }

    // TC3: Tim san pham co don gia bang 0
    @Test
    void testTimSanPhamTheoDonGiaBang0() {
        List<Sanpham> ketQua = service.timTheoDonGia(0);

        assertEquals(1, ketQua.size());
        assertEquals("SP005", ketQua.get(0).getMaSP());
    }

    // TC4: Tim san pham voi don gia khong ton tai
    @Test
    void testTimSanPhamTheoDonGiaKhongTonTai() {
        List<Sanpham> ketQua = service.timTheoDonGia(20000000);

        assertTrue(ketQua.isEmpty());
    }

    // TC5: Validate don gia am
    @Test
    void testTimSanPhamVoiDonGiaAm() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.timTheoDonGia(-100000);
        });
    }
}