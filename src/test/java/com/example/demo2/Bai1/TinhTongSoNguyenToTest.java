package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TinhTongSoNguyenToTest {

    TinhTongSoNguyenTo tt = new TinhTongSoNguyenTo();

    // TC01: Tất cả phần tử đều là số nguyên tố
    @Test
    public void tc01_tatCaLaSoNguyenTo() {
        int[] mang = {2, 3, 5, 7};
        assertEquals(17, tt.tinhTongSoNguyenTo(mang));
    }

    // TC02: Không có số nguyên tố
    @Test
    public void tc02_khongCoSoNguyenTo() {
        int[] mang = {1, 4, 6, 8, 9};
        assertEquals(0, tt.tinhTongSoNguyenTo(mang));
    }

    // TC03: Tất cả phần tử lớn hơn 1000
    @Test
    public void tc03_tatCaLonHon1000() {
        int[] mang = {1001, 2000, 3000};
        assertEquals(0, tt.tinhTongSoNguyenTo(mang));
    }

    // TC04: Mảng chứa số nguyên tố và phần tử không hợp lệ
    @Test
    public void tc04_mangHonHop() {
        int[] mang = {2, 4, 5, 1001, -3, 7, 1};
        assertEquals(14, tt.tinhTongSoNguyenTo(mang));
    }

    // TC05: Mảng rỗng
    @Test
    public void tc05_mangRong() {
        int[] mang = {};
        assertEquals(0, tt.tinhTongSoNguyenTo(mang));
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            tt.tinhTongSoNguyenTo(mang);
        });
    }
}