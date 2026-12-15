package com.example.demo2.Bai2.SInhVien1.TimKiemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSinhVienTheoDiemTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"CNTT"));
        sv.them(new Sinhvien("SV003","Nguyen Van C",22,7.5f,6,"UDPM"));
        sv.them(new Sinhvien("SV004","Nguyen Van D",23,9.0f,7,"CNTT"));
    }

    // TC1: Tìm sinh viên có điểm 7.5
    @Test
    public void testTimSinhVienDiemTonTai(){
        assertEquals(2,sv.timTheoDiem(7.5f).size());
    }

    // TC2: Tìm sinh viên có điểm 8.0
    @Test
    public void testTimSinhVienDiemDuyNhat(){
        assertEquals(1,sv.timTheoDiem(8.0f).size());
    }

    // TC3: Tìm sinh viên có điểm bằng 0
    @Test
    public void testTimSinhVienDiemBangKhong(){
        sv.them(new Sinhvien("SV005","Nguyen Van E",20,0.0f,2,"CNTT"));

        assertEquals(1,sv.timTheoDiem(0.0f).size());
    }

    // TC4: Tìm sinh viên có điểm không tồn tại
    @Test
    public void testTimSinhVienDiemKhongTonTai(){
        assertTrue(sv.timTheoDiem(6.5f).isEmpty());
    }

    // TC5: Validate điểm không hợp lệ
    @Test
    public void testTimSinhVienDiemKhongHopLe(){
        assertThrows(IllegalArgumentException.class,
                ()->sv.timTheoDiem(11.0f));
    }
}