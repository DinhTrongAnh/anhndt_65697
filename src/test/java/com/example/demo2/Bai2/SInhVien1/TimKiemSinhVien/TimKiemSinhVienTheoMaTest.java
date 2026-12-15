package com.example.demo2.Bai2.SInhVien1.TimKiemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSinhVienTheoMaTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"CNTT"));
        sv.them(new Sinhvien("SV003","Tran Van C",22,9.0f,6,"UDPM"));
    }

    // TC1: Tìm sinh viên theo mã tồn tại
    @Test
    public void testTimSinhVienTonTai(){
        Sinhvien kq = sv.timtheoma("SV001");

        assertEquals("SV001",kq.getMaSV());
    }

    // TC2: Tìm sinh viên và kiểm tra đúng tên
    @Test
    public void testTimSinhVienDungTen(){
        Sinhvien kq = sv.timtheoma("SV002");

        assertEquals("Nguyen Van B",kq.getTen());
    }

    // TC3: Tìm sinh viên và kiểm tra đúng điểm
    @Test
    public void testTimSinhVienDungDiem(){
        Sinhvien kq = sv.timtheoma("SV003");

        assertEquals(9.0f,kq.getdiemTrungBinh());
    }

    // TC4: Tìm sinh viên có mã không tồn tại
    @Test
    public void testTimSinhVienKhongTonTai(){
        Sinhvien kq = sv.timtheoma("SV004");

        assertNull(kq);
    }

    // TC5: Validate mã sinh viên rỗng
    @Test
    public void testTimSinhVienMaRong(){
        assertThrows(IllegalArgumentException.class,()->sv.timtheoma(""));
    }
}