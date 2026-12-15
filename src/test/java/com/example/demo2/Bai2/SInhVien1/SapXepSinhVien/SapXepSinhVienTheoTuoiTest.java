package com.example.demo2.Bai2.SInhVien1.SapXepSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SapXepSinhVienTheoTuoiTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",25,7.5f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",20,9.0f,5,"CNTT"));
        sv.them(new Sinhvien("SV003","Nguyen Van C",30,5.0f,6,"UDPM"));
        sv.them(new Sinhvien("SV004","Nguyen Van D",22,8.0f,7,"CNTT"));
    }

    // TC1: Sắp xếp tuổi tăng dần
    @Test
    public void testSapXepTuoiTangDan(){
        var kq = sv.sapXepTheoTuoi("ASC");

        assertEquals(20,kq.get(0).getTuoi());
        assertEquals(22,kq.get(1).getTuoi());
        assertEquals(25,kq.get(2).getTuoi());
        assertEquals(30,kq.get(3).getTuoi());
    }

    // TC2: Sắp xếp tuổi giảm dần
    @Test
    public void testSapXepTuoiGiamDan(){
        var kq = sv.sapXepTheoTuoi("DESC");

        assertEquals(30,kq.get(0).getTuoi());
        assertEquals(25,kq.get(1).getTuoi());
        assertEquals(22,kq.get(2).getTuoi());
        assertEquals(20,kq.get(3).getTuoi());
    }

    // TC3: Kiểm tra sắp xếp khi có tuổi bằng nhau
    @Test
    public void testSapXepTuoiBangNhau(){
        sv.them(new Sinhvien("SV005","Nguyen Van E",20,8.5f,8,"CNTT"));

        var kq = sv.sapXepTheoTuoi("ASC");

        assertEquals(20,kq.get(0).getTuoi());
        assertEquals(20,kq.get(1).getTuoi());
    }

    // TC4: Kiểm tra số lượng sinh viên sau khi sắp xếp
    @Test
    public void testSapXepKhongMatSinhVien(){
        var kq = sv.sapXepTheoTuoi("ASC");

        assertEquals(4,kq.size());
    }

    // TC5: Validate thứ tự sắp xếp không hợp lệ
    @Test
    public void testSapXepThuTuKhongHopLe(){
        assertThrows(IllegalArgumentException.class,
                () -> sv.sapXepTheoTuoi("ABC"));
    }
}