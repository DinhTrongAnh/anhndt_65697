package com.example.demo2.Bai2.SInhVien1.TimKiemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSinhVienTheoKyHocTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"CNTT"));
        sv.them(new Sinhvien("SV003","Nguyen Van C",22,9.0f,4,"UDPM"));
        sv.them(new Sinhvien("SV004","Nguyen Van D",23,8.5f,6,"CNTT"));
    }

    // TC1: Tìm sinh viên thuộc kỳ học có nhiều sinh viên
    @Test
    public void testTimSinhVienCungKyHoc(){
        assertEquals(2,sv.timTheoKyHoc(4).size());
    }

    // TC2: Tìm sinh viên thuộc kỳ học chỉ có một sinh viên
    @Test
    public void testTimSinhVienMotKyHoc(){
        assertEquals(1,sv.timTheoKyHoc(5).size());
    }

    // TC3: Tìm sinh viên thuộc kỳ học đầu tiên
    @Test
    public void testTimSinhVienKyHocDauTien(){
        sv.them(new Sinhvien("SV005","Nguyen Van E",20,7.0f,1,"CNTT"));

        assertEquals(1,sv.timTheoKyHoc(1).size());
    }

    // TC4: Tìm sinh viên thuộc kỳ học không có kết quả
    @Test
    public void testTimSinhVienKyHocKhongTonTai(){
        assertTrue(sv.timTheoKyHoc(10).isEmpty());
    }

    // TC5: Validate kỳ học không hợp lệ
    @Test
    public void testTimSinhVienKyHocKhongHopLe(){
        assertThrows(IllegalArgumentException.class,
                ()->sv.timTheoKyHoc(13));
    }
}