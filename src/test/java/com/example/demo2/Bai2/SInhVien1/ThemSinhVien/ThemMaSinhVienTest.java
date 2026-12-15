package com.example.demo2.Bai2.SInhVien1.ThemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemMaSinhVienTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
    }

    // TC1: Thêm sinh viên với mã mới hợp lệ
    @Test
    public void testThemMaSinhVienHopLe(){
        Sinhvien svMoi = new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"UDPM");
        sv.them(svMoi);

        assertEquals("SV002",sv.timtheoma("SV002").getMaSV());
    }

    // TC2: Thêm sinh viên với mã khác mã đã tồn tại
    @Test
    public void testThemMaSinhVienKhac(){
        Sinhvien svMoi = new Sinhvien("SV003","Nguyen Van C",22,7.0f,3,"CNTT");
        sv.them(svMoi);

        assertEquals("SV003",sv.timtheoma("SV003").getMaSV());
    }

    // TC3: Thêm sinh viên có mã đã tồn tại
    @Test
    public void testThemMaSinhVienBiTrung(){
        Sinhvien svMoi = new Sinhvien("SV001","Nguyen Van B",21,8.0f,5,"UDPM");

        assertThrows(IllegalArgumentException.class,()->sv.them(svMoi));
    }

    // TC4: Kiểm tra không cho phép thêm mã bị trùng sau khi đã thêm
    @Test
    public void testThemMaSinhVienTrungSauKhiThem(){
        Sinhvien svMoi = new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"UDPM");
        sv.them(svMoi);

        Sinhvien svTrung = new Sinhvien("SV002","Nguyen Van C",22,9.0f,6,"CNTT");

        assertThrows(IllegalArgumentException.class,()->sv.them(svTrung));
    }

    // TC5: Validate mã sinh viên rỗng
    @Test
    public void testThemMaSinhVienRong(){
        Sinhvien svMoi = new Sinhvien("","Nguyen Van B",21,8.0f,5,"UDPM");

        assertThrows(IllegalArgumentException.class,()->sv.them(svMoi));
    }
}