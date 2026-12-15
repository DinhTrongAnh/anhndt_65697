package com.example.demo2.Bai2.SInhVien1.TimKiemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSinhVienTheoKhoangDiemTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,5.0f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",21,7.0f,5,"CNTT"));
        sv.them(new Sinhvien("SV003","Nguyen Van C",22,8.5f,6,"UDPM"));
        sv.them(new Sinhvien("SV004","Nguyen Van D",23,9.5f,7,"CNTT"));
    }

    // TC1: Tìm sinh viên trong khoảng điểm 5 đến 8
    @Test
    public void testTimSinhVienTrongKhoangDiem(){
        assertEquals(2,sv.timTheoKhoangDiem(5,8).size());
    }

    // TC2: Tìm sinh viên có điểm nằm trong khoảng rộng
    @Test
    public void testTimSinhVienKhoangDiemRong(){
        assertEquals(4,sv.timTheoKhoangDiem(0,10).size());
    }

    // TC3: Tìm sinh viên có điểm bằng giới hạn khoảng
    @Test
    public void testTimSinhVienDiemBangGioiHan(){
        assertEquals(1,sv.timTheoKhoangDiem(5,5).size());
    }

    // TC4: Tìm sinh viên trong khoảng không có kết quả
    @Test
    public void testTimSinhVienKhongCoKetQua(){
        assertTrue(sv.timTheoKhoangDiem(1,3).isEmpty());
    }

    // TC5: Validate khoảng điểm không hợp lệ
    @Test
    public void testTimSinhVienKhoangDiemKhongHopLe(){
        assertThrows(IllegalArgumentException.class,
                ()->sv.timTheoKhoangDiem(8,5));
    }
}