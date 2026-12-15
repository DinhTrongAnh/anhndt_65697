package com.example.demo2.Bai2.NhanVien1.SuaNhanVien;

import com.example.demo2.Bai2.NhanVien1.Nhanvien;
import com.example.demo2.Bai2.NhanVien1.NhanVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SuaToanBoThongTinNhanVienTest {

    private NhanVienService service;

    @BeforeEach
    void setUp() {
        service = new NhanVienService();

        service.them(new Nhanvien(
                "NV001", "Nguyen Van An", 25,
                15000, "IT", "Nhan vien"
        ));

        service.them(new Nhanvien(
                "NV002", "Tran Van Binh", 30,
                20000, "HR", "Truong phong"
        ));
    }

    // TC1: Sua toan bo thong tin nhan vien
    @Test
    void testSuaToanBoThongTinThanhCong() {
        Nhanvien nvMoi = new Nhanvien(
                "NV001", "Nguyen Van Nam", 35,
                25000, "Ke toan", "Quan ly"
        );

        service.sua(nvMoi);

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals("Nguyen Van Nam", nv.getTen());
        assertEquals(35, nv.getTuoi());
        assertEquals(25000, nv.getLuong());
        assertEquals("Ke toan", nv.getPhongBan());
        assertEquals("Quan ly", nv.getChucVu());
    }

    // TC2: Kiem tra ma nhan vien khong thay doi
    @Test
    void testSuaThongTinGiuNguyenMaNhanVien() {
        Nhanvien nvMoi = new Nhanvien(
                "NV001", "Nguyen Van Nam", 35,
                25000, "Ke toan", "Quan ly"
        );

        service.sua(nvMoi);

        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals("NV001", nv.getMaNV());
    }

    // TC3: Nhan vien khac khong bi thay doi
    @Test
    void testSuaNhanVienKhongAnhHuongNhanVienKhac() {
        Nhanvien nvMoi = new Nhanvien(
                "NV001", "Nguyen Van Nam", 35,
                25000, "Ke toan", "Quan ly"
        );

        service.sua(nvMoi);

        Nhanvien nv2 = service.timTheoMa("NV002");

        assertEquals("Tran Van Binh", nv2.getTen());
        assertEquals(30, nv2.getTuoi());
        assertEquals(20000, nv2.getLuong());
        assertEquals("HR", nv2.getPhongBan());
        assertEquals("Truong phong", nv2.getChucVu());
    }

    // TC4: Sua nhan vien khong ton tai
    @Test
    void testSuaNhanVienKhongTonTai() {
        Nhanvien nvMoi = new Nhanvien(
                "NV999", "Nguyen Van Nam", 35,
                25000, "Ke toan", "Quan ly"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(nvMoi);
        });
    }

    // TC5: Validate thong tin khong hop le
    @Test
    void testSuaNhanVienThongTinKhongHopLe() {
        Nhanvien nvMoi = new Nhanvien(
                "NV001", "Nguyen Van Nam", 15,
                25000, "Ke toan", "Quan ly"
        );

        assertThrows(IllegalArgumentException.class, () -> {
            service.sua(nvMoi);
        });

        // Kiem tra du lieu cu khong bi thay doi
        Nhanvien nv = service.timTheoMa("NV001");

        assertEquals("Nguyen Van An", nv.getTen());
        assertEquals(25, nv.getTuoi());
        assertEquals(15000, nv.getLuong());
    }
}