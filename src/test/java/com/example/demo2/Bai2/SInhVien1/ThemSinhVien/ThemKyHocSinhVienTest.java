package com.example.demo2.Bai2.SInhVien1.ThemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class ThemKyHocSinhVienTest {
    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
    }

    @Test
    public void TC1_themKyHocMin(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 1,"UDPM");
        sv.them(svMoi);
        Sinhvien kq = sv.timtheoma("SV001");
        assertEquals(1,kq.getKyHoc());
    }

    @Test
    public void TC2_themKyHocNho(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 0,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.them(svMoi));
    }

    @Test
    public void TC3_themKyHocMax(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 12,"UDPM");
        sv.them(svMoi);
        Sinhvien kq = sv.timtheoma("SV001");
        assertEquals(12,kq.getKyHoc());
    }

    @Test
    public void TC4_themKyHocLon(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 13,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.them(svMoi));
    }

    @Test
    public void TC5_themTenTrong(){
        Sinhvien svMoi = new Sinhvien("SV001","", 20, 7.5f, 1,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.them(svMoi));
    }

    @Test
    public void TC6_themNull(){
        assertThrows(IllegalArgumentException.class, ()->sv.them(null));
    }
}