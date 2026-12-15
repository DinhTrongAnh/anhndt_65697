package com.example.demo2.Bai2.SInhVien1.SuaSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

public class SuaChuyenNganhSinhVienTest {
    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 4,"UDPM"));
    }

    @Test
    public void TC1_suahople(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 4,"CNTT");
        sv.sua(svMoi);
        Sinhvien kq = sv.timtheoma("SV001");
        assertEquals("CNTT",kq.getchuyenNganh());
    }

    @Test
    public void TC2_suachuyennganhtrong(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 4,"");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }

    @Test
    public void TC3_suachuyennganhnull(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van A", 20, 7.5f, 4,null);
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }

    @Test
    public void TC4_suasinhvienkhongtonTai(){
        Sinhvien svMoi = new Sinhvien("SV002","Nguyen Van B", 20, 7.5f, 4,"CNTT");
        assertThrows(IllegalArgumentException.class, ()->sv.sua(svMoi));
    }
}
