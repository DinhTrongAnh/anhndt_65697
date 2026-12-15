package com.example.demo2.Bai2.SInhVien1.SuaSinhVien;

import static org.junit.jupiter.api.Assertions.*;

import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class SuaKyHocSinhVienTest {
    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 4,"UDPM"));
    }

    @Test
    public void TC1_suahople(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 6,"UDPM");
        sv.sua(svMoi);
        Sinhvien kq = sv.timtheoma("SV001");
        assertEquals(6,kq.getKyHoc());
    }

    @Test
    public void TC2_suakyhocnho(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 0,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }

    @Test
    public void TC3_suakyhoctruot(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 13,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }

    @Test
    public void TC4_suakyhocbien(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 1,"UDPM");
        assertDoesNotThrow(()->sv.sua(svMoi));
    }

    @Test
    public void TC5_suatentrong(){
        Sinhvien svMoi = new Sinhvien("SV001","", 20, 7.5f, 6,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }
}