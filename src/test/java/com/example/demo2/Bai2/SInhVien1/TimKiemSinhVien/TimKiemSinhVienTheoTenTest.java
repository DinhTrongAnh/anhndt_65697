package com.example.demo2.Bai2.SInhVien1.TimKiemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TimKiemSinhVienTheoTenTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",21,8.0f,5,"CNTT"));
        sv.them(new Sinhvien("SV003","Nguyen Van A",22,9.0f,6,"UDPM"));
    }

    // TC1: Tìm sinh viên theo tên tồn tại
    @Test
    public void testTimSinhVienTheoTenTonTai(){
        assertEquals(2,sv.timTheoTen("Nguyen Van A").size());
    }

    // TC2: Tìm sinh viên có tên duy nhất
    @Test
    public void testTimSinhVienTheoTenDuyNhat(){
        assertEquals(1,sv.timTheoTen("Nguyen Van B").size());
    }

    // TC3: Tìm kiếm không phân biệt chữ hoa chữ thường
    @Test
    public void testTimSinhVienKhongPhanBietHoaThuong(){
        assertEquals(2,sv.timTheoTen("NGUYEN VAN A").size());
    }

    // TC4: Tìm sinh viên theo tên không tồn tại
    @Test
    public void testTimSinhVienTheoTenKhongTonTai(){
        assertTrue(sv.timTheoTen("Tran Van C").isEmpty());
    }

    // TC5: Validate tên tìm kiếm rỗng
    @Test
    public void testTimSinhVienTenRong(){
        assertThrows(IllegalArgumentException.class,()->sv.timTheoTen(""));
    }
}