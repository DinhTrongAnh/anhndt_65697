package com.example.demo2.Bai2.SInhVien1.ThemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemChuyenNganhSinhVienTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
    }

    // TC1: Thêm sinh viên với chuyên ngành UDPM
    @Test
    public void testThemChuyenNganhUDPM(){
        Sinhvien svMoi = new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"UDPM");
        sv.them(svMoi);

        assertEquals("UDPM",sv.timtheoma("SV002").getchuyenNganh());
    }

    // TC2: Thêm sinh viên với chuyên ngành CNTT
    @Test
    public void testThemChuyenNganhCNTT(){
        Sinhvien svMoi = new Sinhvien("SV003","Nguyen Van C",22,7.0f,4,"CNTT");
        sv.them(svMoi);

        assertEquals("CNTT",sv.timtheoma("SV003").getchuyenNganh());
    }

    // TC3: Thêm sinh viên với chuyên ngành có chữ thường
    @Test
    public void testThemChuyenNganhChuThuong(){
        Sinhvien svMoi = new Sinhvien("SV004","Nguyen Van D",20,8.5f,6,"cong nghe thong tin");
        sv.them(svMoi);

        assertEquals("cong nghe thong tin",sv.timtheoma("SV004").getchuyenNganh());
    }

    // TC4: Thêm sinh viên với chuyên ngành có khoảng trắng
    @Test
    public void testThemChuyenNganhCoKhoangTrang(){
        Sinhvien svMoi = new Sinhvien("SV005","Nguyen Van E",23,9.0f,7,"Thiet ke do hoa");
        sv.them(svMoi);

        assertEquals("Thiet ke do hoa",sv.timtheoma("SV005").getchuyenNganh());
    }

    // TC5: Validate chuyên ngành rỗng
    @Test
    public void testThemChuyenNganhRong(){
        Sinhvien svMoi = new Sinhvien("SV006","Nguyen Van F",20,7.5f,4,"");

        assertThrows(IllegalArgumentException.class,()->sv.them(svMoi));
    }
}