package com.example.demo2.Bai2.SInhVien1.ThemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class ThemTuoiSinhVienTest {
    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
    }

    @Test
    public void TC1_themTuoiMin(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 18, 7.5f, 4,"UDPM");
        sv.them(svMoi);
        Sinhvien kq = sv.timtheoma("SV001");
        assertEquals(18,kq.getTuoi());
    }

    @Test
    public void TC2_themTuoiNho(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 17, 7.5f, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.them(svMoi));
    }

    @Test
    public void TC3_themTuoiMax(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 60, 7.5f, 4,"UDPM");
        sv.them(svMoi);
        Sinhvien kq = sv.timtheoma("SV001");
        assertEquals(60,kq.getTuoi());
    }

    @Test
    public void TC4_themTuoiLon(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 61, 7.5f, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.them(svMoi));
    }

    @Test
    public void TC5_themTenTrong(){
        Sinhvien svMoi = new Sinhvien("SV001","", 20, 7.5f, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.them(svMoi));
    }

    @Test
    public void TC6_themNull(){
        assertThrows(IllegalArgumentException.class, ()->sv.them(null));
    }
}