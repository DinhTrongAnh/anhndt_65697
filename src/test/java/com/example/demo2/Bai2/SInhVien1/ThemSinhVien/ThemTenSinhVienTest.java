package com.example.demo2.Bai2.SInhVien1.ThemSinhVien;

import com.example.demo2.Bai2.SinhVien1.Sinhvien;
import com.example.demo2.Bai2.SinhVien1.SinhVienService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ThemTenSinhVienTest {

    SinhVienService sv;

    @BeforeEach
    public void setUp(){
        sv = new SinhVienService();
        sv.them(new Sinhvien("SV001","Nguyen Van A",20,7.5f,4,"UDPM"));
    }

    // TC1: Thêm sinh viên với tên hợp lệ
    @Test
    public void testThemTenSinhVienHopLe(){
        Sinhvien svMoi = new Sinhvien("SV002","Tran Van B",21,8.0f,5,"UDPM");
        sv.them(svMoi);

        assertEquals("Tran Van B",sv.timtheoma("SV002").getTen());
    }

    // TC2: Thêm sinh viên với tên có dấu tiếng Việt
    @Test
    public void testThemTenSinhVienCoDau(){
        Sinhvien svMoi = new Sinhvien("SV003","Nguyễn Văn C",20,7.0f,4,"CNTT");
        sv.them(svMoi);

        assertEquals("Nguyễn Văn C",sv.timtheoma("SV003").getTen());
    }

    // TC3: Thêm sinh viên với tên có nhiều khoảng trắng
    @Test
    public void testThemTenSinhVienNhieuKhoangTrang(){
        Sinhvien svMoi = new Sinhvien("SV004","Nguyen Van D",22,8.5f,6,"UDPM");
        sv.them(svMoi);

        assertEquals("Nguyen Van D",sv.timtheoma("SV004").getTen());
    }

    // TC4: Thêm sinh viên với tên dài
    @Test
    public void testThemTenSinhVienDai(){
        Sinhvien svMoi = new Sinhvien("SV005","Nguyen Thi Minh Anh",23,9.0f,7,"CNTT");
        sv.them(svMoi);

        assertEquals("Nguyen Thi Minh Anh",sv.timtheoma("SV005").getTen());
    }

    // TC5: Validate tên sinh viên rỗng
    @Test
    public void testThemTenSinhVienRong(){
        Sinhvien svMoi = new Sinhvien("SV006","",20,7.5f,4,"UDPM");

        assertThrows(IllegalArgumentException.class,()->sv.them(svMoi));
    }
}