package com.example.demo2.Bai2.SInhVien1.ThemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemDayDuThongTinSinhVienTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
    }

    // TC1: Thêm sinh viên với đầy đủ thông tin hợp lệ
    @Test
    public void testThemSinhVienDayDuThongTin(){
        Sinhvien svMoi = new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"CNTT");
        sv.them(svMoi);

        Sinhvien kq = sv.timtheoma("SV002");

        assertEquals("SV002",kq.getMaSV());
        assertEquals("Nguyen Van B",kq.getTen());
        assertEquals(21,kq.getTuoi());
        assertEquals(8.0f,kq.getdiemTrungBinh());
        assertEquals(5,kq.getKyHoc());
        assertEquals("CNTT",kq.getchuyenNganh());
    }

    // TC2: Thêm sinh viên với điểm trung bình thấp
    @Test
    public void testThemSinhVienDiemThap(){
        Sinhvien svMoi = new Sinhvien("SV003","Nguyen Van C",19,2.0f,2,"UDPM");
        sv.them(svMoi);

        assertEquals(2.0f,sv.timtheoma("SV003").getdiemTrungBinh());
    }

    // TC3: Thêm sinh viên với tuổi lớn
    @Test
    public void testThemSinhVienTuoiLon(){
        Sinhvien svMoi = new Sinhvien("SV004","Nguyen Van D",60,9.0f,12,"CNTT");
        sv.them(svMoi);

        assertEquals(60,sv.timtheoma("SV004").getTuoi());
    }

    // TC4: Thêm sinh viên với thông tin khác
    @Test
    public void testThemSinhVienThongTinKhac(){
        Sinhvien svMoi = new Sinhvien("SV005","Tran Thi E",25,10.0f,8,"Thiet ke do hoa");
        sv.them(svMoi);

        Sinhvien kq = sv.timtheoma("SV005");

        assertEquals("SV005",kq.getMaSV());
        assertEquals("Tran Thi E",kq.getTen());
        assertEquals(25,kq.getTuoi());
        assertEquals(10.0f,kq.getdiemTrungBinh());
        assertEquals(8,kq.getKyHoc());
        assertEquals("Thiet ke do hoa",kq.getchuyenNganh());
    }

    // TC5: Validate sinh viên null
    @Test
    public void testThemSinhVienNull(){
        assertThrows(IllegalArgumentException.class,()->sv.them(null));
    }
}