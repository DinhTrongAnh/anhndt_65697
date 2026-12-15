package com.example.demo2.Bai2.SInhVien1.SuaSinhVien;

import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert

import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class SinhVienServiceTest {
    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 4,"UDPM"));
    }

    @Test
    public void TC1_suahople(){
        Sinhvien svMoi =new Sinhvien("SV001","Nguyen Van A", 20, 9.5f, 4,"UDPM");
        sv.sua(svMoi);
        Sinhvien kq =sv.timtheoma("SV001");
        assertEquals(9.5f,kq.getdiemTrungBinh());
    }
    @Test
    public void TC2_suadiemam(){
        Sinhvien svMoi =new Sinhvien("SV001","Nguyen Van A", 20, -9, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }

    @Test
    public void TC2_suadiemlon(){
        Sinhvien svMoi =new Sinhvien("SV001","Nguyen Van A", 20, 11, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }

    @Test
    public void TC2_suatentrong(){
        Sinhvien svMoi =new Sinhvien("SV001","", 20, 9, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }

}

