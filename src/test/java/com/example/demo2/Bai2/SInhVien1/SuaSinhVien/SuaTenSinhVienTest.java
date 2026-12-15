package com.example.demo2.Bai2.SInhVien1.SuaSinhVien;
import static org.junit.jupiter.api.Assertions.*;

import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class SuaTenSinhVienTest {
    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 4,"UDPM"));
    }

    @Test
    public void TC1_suahople(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van B", 20, 7.5f, 4,"UDPM");
        sv.sua(svMoi);
        Sinhvien kq = sv.timtheoma("SV001");
        assertEquals("Nguyen Van B",kq.getTen());
    }

    @Test
    public void TC2_suatenrong(){
        Sinhvien svMoi = new Sinhvien("SV001","", 20, 7.5f, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }

    @Test
    public void TC3_suatennull(){
        Sinhvien svMoi = new Sinhvien("SV001",null, 20, 7.5f, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }

    @Test
    public void TC4_suasinhvienkhongtonTai(){
        Sinhvien svMoi = new Sinhvien("SV002","Nguyen Van B", 20, 7.5f, 4,"UDPM");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }
}
