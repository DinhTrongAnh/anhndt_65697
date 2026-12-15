package com.example.demo2.Bai2.SInhVien1.SapXepSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SapXepSinhVienTheoDiemTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
        sv.them(new Sinhvien("SV002","Nguyen Van B",21,9.0f,5,"CNTT"));
        sv.them(new Sinhvien("SV003","Nguyen Van C",22,5.0f,6,"UDPM"));
        sv.them(new Sinhvien("SV004","Nguyen Van D",23,8.0f,7,"CNTT"));
    }

    // TC1: Sắp xếp điểm trung bình tăng dần
    @Test
    public void testSapXepDiemTangDan(){
        var kq = sv.sapXepTheoDiem("ASC");

        assertEquals(5.0f,kq.get(0).getdiemTrungBinh());
        assertEquals(7.5f,kq.get(1).getdiemTrungBinh());
        assertEquals(8.0f,kq.get(2).getdiemTrungBinh());
        assertEquals(9.0f,kq.get(3).getdiemTrungBinh());
    }

    // TC2: Sắp xếp điểm trung bình giảm dần
    @Test
    public void testSapXepDiemGiamDan(){
        var kq = sv.sapXepTheoDiem("DESC");

        assertEquals(9.0f,kq.get(0).getdiemTrungBinh());
        assertEquals(8.0f,kq.get(1).getdiemTrungBinh());
        assertEquals(7.5f,kq.get(2).getdiemTrungBinh());
        assertEquals(5.0f,kq.get(3).getdiemTrungBinh());
    }

    // TC3: Kiểm tra sắp xếp khi có điểm bằng nhau
    @Test
    public void testSapXepDiemBangNhau(){
        sv.them(new Sinhvien("SV005","Nguyen Van E",24,7.5f,8,"CNTT"));

        var kq = sv.sapXepTheoDiem("ASC");

        assertEquals(7.5f,kq.get(1).getdiemTrungBinh());
        assertEquals(7.5f,kq.get(2).getdiemTrungBinh());
    }

    // TC4: Kiểm tra số lượng sinh viên sau khi sắp xếp
    @Test
    public void testSapXepKhongMatSinhVien(){
        var kq = sv.sapXepTheoDiem("ASC");

        assertEquals(4,kq.size());
    }

    // TC5: Validate thứ tự sắp xếp không hợp lệ
    @Test
    public void testSapXepThuTuKhongHopLe(){
        assertThrows(IllegalArgumentException.class,
                () -> sv.sapXepTheoDiem("ABC"));
    }
}