package com.example.demo2.Bai2.SInhVien1.TimKiemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSinhVienTheoKhoangTuoiTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",25,8.0f,5,"CNTT"));
        sv.them(new Sinhvien("SV003","Nguyen Van C",30,9.0f,6,"UDPM"));
        sv.them(new Sinhvien("SV004","Nguyen Van D",35,8.5f,7,"CNTT"));
    }

    // TC1: Tìm sinh viên trong khoảng tuổi từ 20 đến 30
    @Test
    public void testTimSinhVienTrongKhoangTuoi(){
        assertEquals(3,sv.timTheoKhoangTuoi(20,30).size());
    }

    // TC2: Tìm sinh viên trong khoảng tuổi từ 18 đến 60
    @Test
    public void testTimSinhVienKhoangTuoiRong(){
        assertEquals(4,sv.timTheoKhoangTuoi(18,60).size());
    }

    // TC3: Tìm sinh viên có tuổi bằng giới hạn khoảng
    @Test
    public void testTimSinhVienTuoiBangGioiHan(){
        assertEquals(1,sv.timTheoKhoangTuoi(25,25).size());
    }

    // TC4: Tìm sinh viên trong khoảng tuổi không có kết quả
    @Test
    public void testTimSinhVienKhongCoKetQua(){
        assertTrue(sv.timTheoKhoangTuoi(40,50).isEmpty());
    }

    // TC5: Validate khoảng tuổi không hợp lệ
    @Test
    public void testTimSinhVienKhoangTuoiKhongHopLe(){
        assertThrows(IllegalArgumentException.class,
                ()->sv.timTheoKhoangTuoi(30,20));
    }
}