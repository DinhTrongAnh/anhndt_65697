package com.example.demo2.Bai2.SanPham1.ThemSanPham;

import com.example.demo2.Bai2.SanPham1.Sanpham;
import com.example.demo2.Bai2.SanPham1.SanPhamService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemSanPhamDayDuThongTinTest {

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

    // TC1: Them san pham day du thong tin
    @Test
    void testThemSanPhamDayDuThongTin() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop Asus", 15,
                12000000, "May tinh", "Asus"
        );

        service.them(sp);

        assertEquals(3, service.getDanhSach().size());
        assertNotNull(service.timTheoMa("SP003"));
    }

    // TC2: Them san pham co so luong bang 0
    @Test
    void testThemSanPhamSoLuongBang0() {
        Sanpham sp = new Sanpham(
                "SP003", "Laptop HP", 0,
                10000000, "May tinh", "HP"
        );

        service.them(sp);

        assertNotNull(service.timTheoMa("SP003"));
        assertEquals(0, service.timTheoMa("SP003").getSoLuong());
    }

    // TC3: Them san pham co don gia bang 0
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

    // TC4: Kiem tra toan bo thong tin sau khi them
    @Test
    void testKiemTraDayDuThongTinSanPham() {
        Sanpham sp = new Sanpham(
                "SP003", "Chuot Logitech", 50,
                550000, "Phu kien", "Logitech"
        );

        service.them(sp);

        Sanpham ketQua = service.timTheoMa("SP003");

        assertNotNull(ketQua);
        assertEquals("SP003", ketQua.getMaSP());
        assertEquals("Chuot Logitech", ketQua.getTenSP());
        assertEquals(50, ketQua.getSoLuong());
        assertEquals(550000, ketQua.getDonGia());
        assertEquals("Phu kien", ketQua.getDanhMuc());
        assertEquals("Logitech", ketQua.getThuongHieu());
    }

    // TC5: Validate thong tin san pham khong hop le
    @Test
    void testThemSanPhamThongTinKhongHopLe() {
        Sanpham sp = new Sanpham(
                "SP003", "", -5,
                -100000, "May tinh", "Asus"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.them(sp);
        });

        assertEquals(2, service.getDanhSach().size());
        assertNull(service.timTheoMa("SP003"));
    }
}