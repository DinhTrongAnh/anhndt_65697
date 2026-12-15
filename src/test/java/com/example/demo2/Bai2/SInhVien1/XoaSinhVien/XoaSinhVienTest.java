package com.example.demo2.Bai2.SInhVien1.XoaSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class XoaSinhVienTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"CNTT"));
    }

    // TC1: Xóa sinh viên có mã tồn tại
    @Test
    public void testXoaSinhVienTonTai(){
        sv.xoa("SV001");

        assertNull(sv.timtheoma("SV001"));
    }

    // TC2: Xóa sinh viên thứ hai
    @Test
    public void testXoaSinhVienThuHai(){
        sv.xoa("SV002");

        assertNull(sv.timtheoma("SV002"));
    }

    // TC3: Xóa một sinh viên và kiểm tra sinh viên còn lại
    @Test
    public void testXoaSinhVienKhongAnhHuongSinhVienKhac(){
        sv.xoa("SV001");

        assertNull(sv.timtheoma("SV001"));
        assertEquals("SV002",sv.timtheoma("SV002").getMaSV());
    }

    // TC4: Xóa sinh viên không tồn tại
    @Test
    public void testXoaSinhVienKhongTonTai(){
        assertThrows(IllegalArgumentException.class,()->sv.xoa("SV003"));
    }

    // TC5: Validate mã sinh viên rỗng
    @Test
    public void testXoaSinhVienMaRong(){
        assertThrows(IllegalArgumentException.class,()->sv.xoa(""));
    }
}
