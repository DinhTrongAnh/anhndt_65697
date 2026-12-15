package com.example.demo2.Bai2.SInhVien1.ThemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class ThemDiemSinhVienTest {
    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
    }

    @Test
    public void TC1_themhople(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 4,"UDPM");
        sv.them(svMoi);
        Sinhvien kq = sv.timtheoma("SV001");
        assertEquals(7.5f,kq.getdiemTrungBinh());
    }

    @Test
    public void TC2_themdiemam(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, -1, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.them(svMoi));
    }

    @Test
    public void TC3_themdiemlon(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 11, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.them(svMoi));
    }

    @Test
    public void TC4_themdiembien(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 0, 4,"UDPM");
        assertDoesNotThrow(()->sv.them(svMoi));
    }

    @Test
    public void TC5_themtenrong(){
        Sinhvien svMoi = new Sinhvien("SV001","", 20, 7.5f, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.them(svMoi));
    }

    @Test
    public void TC6_themnull(){
        assertThrows(IllegalArgumentException.class, ()->sv.them(null));
    }
}