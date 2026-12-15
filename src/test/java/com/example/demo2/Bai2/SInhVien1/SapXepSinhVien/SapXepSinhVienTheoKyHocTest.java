package com.example.demo2.Bai2.SInhVien1.SapXepSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SapXepSinhVienTheoKyHocTest {

    private SinhVienService service;

    @BeforeEach
    void setUp() {
        service = new SinhVienService();

        service.them(new Sinhvien(
                "SV001", "Nguyen Van A", 20, 8.0f, 3, "CNTT"));

        service.them(new Sinhvien(
                "SV002", "Nguyen Van B", 21, 7.0f, 1, "KTPM"));

        service.them(new Sinhvien(
                "SV003", "Nguyen Van C", 22, 9.0f, 4, "CNTT"));

        service.them(new Sinhvien(
                "SV004", "Nguyen Van D", 23, 6.0f, 2, "QTKD"));
    }

    // TC1: Sắp xếp kỳ học tăng dần
    @Test
    void testSapXepKyHocTangDan() {
        List<Sinhvien> kq = service.sapXepTheoKyHoc("ASC");

        assertEquals(1, kq.get(0).getKyHoc());
        assertEquals(2, kq.get(1).getKyHoc());
        assertEquals(3, kq.get(2).getKyHoc());
        assertEquals(4, kq.get(3).getKyHoc());
    }

    // TC2: Sắp xếp kỳ học giảm dần
    @Test
    void testSapXepKyHocGiamDan() {
        List<Sinhvien> kq = service.sapXepTheoKyHoc("DESC");

        assertEquals(4, kq.get(0).getKyHoc());
        assertEquals(3, kq.get(1).getKyHoc());
        assertEquals(2, kq.get(2).getKyHoc());
        assertEquals(1, kq.get(3).getKyHoc());
    }

    // TC3: Sinh viên có cùng kỳ học
    @Test
    void testSinhVienTrungKyHoc() {
        service.them(new Sinhvien(
                "SV005", "Nguyen Van E", 24, 8.5f, 2, "CNTT"));

        List<Sinhvien> kq = service.sapXepTheoKyHoc("ASC");

        assertEquals(2, kq.get(1).getKyHoc());
        assertEquals(2, kq.get(2).getKyHoc());
    }

    // TC4: Kiểm tra số lượng sinh viên sau khi sắp xếp
    @Test
    void testSoLuongSinhVienSauKhiSapXep() {
        List<Sinhvien> kq = service.sapXepTheoKyHoc("ASC");

        assertEquals(4, kq.size());
    }

    // TC5: Validate thứ tự sắp xếp không hợp lệ
    @Test
    void testValidateThuTuSapXep() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.sapXepTheoKyHoc("ABC");
        });
    }
}