package com.example.demo2.Bai2.SInhVien1.TimKiemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSinhVienTheoChuyenNganhTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"CNTT"));
        sv.them(new Sinhvien("SV003","Nguyen Van C",22,9.0f,6,"UDPM"));
        sv.them(new Sinhvien("SV004","Nguyen Van D",23,8.5f,7,"CNTT"));
    }

    // TC1: Tìm chuyên ngành có nhiều sinh viên
    @Test
    public void testTimChuyenNganhCoNhieuSinhVien(){
        assertEquals(2,sv.timTheoChuyenNganh("UDPM").size());
    }

    // TC2: Tìm chuyên ngành chỉ có một sinh viên
    @Test
    public void testTimChuyenNganhMotSinhVien(){
        sv.them(new Sinhvien("SV005","Nguyen Van E",24,7.0f,8,"KTPM"));

        assertEquals(1,sv.timTheoChuyenNganh("KTPM").size());
    }

    // TC3: Tìm kiếm không phân biệt chữ hoa chữ thường
    @Test
    public void testTimChuyenNganhKhongPhanBietHoaThuong(){
        assertEquals(2,sv.timTheoChuyenNganh("udpm").size());
    }

    // TC4: Tìm chuyên ngành không tồn tại
    @Test
    public void testTimChuyenNganhKhongTonTai(){
        assertTrue(sv.timTheoChuyenNganh("Marketing").isEmpty());
    }

    // TC5: Validate chuyên ngành rỗng
    @Test
    public void testTimChuyenNganhRong(){
        assertThrows(IllegalArgumentException.class,()->sv.timTheoChuyenNganh(""));
    }
}