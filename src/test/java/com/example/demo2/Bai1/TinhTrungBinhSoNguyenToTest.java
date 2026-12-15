package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TinhTrungBinhSoNguyenToTest {

    TinhTrungBinhSoNguyenTo tb = new TinhTrungBinhSoNguyenTo();

    // TC01: Tất cả phần tử đều là số nguyên tố
    @Test
    public void tc01_tatCaLaSoNguyenTo() {
        int[] mang = {2, 3, 5, 7};

        assertEquals(4.25, tb.tinhTrungBinhSoNguyenTo(mang), 0.001);
    }

    // TC02: Không có số nguyên tố
    @Test
    public void tc02_khongCoSoNguyenTo() {
        int[] mang = {1, 4, 6, 8, 9};

        assertEquals(0, tb.tinhTrungBinhSoNguyenTo(mang), 0.001);
    }

    // TC03: Tất cả phần tử lớn hơn 1000
    @Test
    public void tc03_tatCaLonHon1000() {
        int[] mang = {1001, 2000, 3000};

        assertEquals(0, tb.tinhTrungBinhSoNguyenTo(mang), 0.001);
    }

    // TC04: Mảng hỗn hợp
    @Test
    public void tc04_mangHonHop() {
        int[] mang = {2, 4, 5, 1001, -3, 7, 1};

        assertEquals(14.0 / 3, tb.tinhTrungBinhSoNguyenTo(mang), 0.001);
    }

    // TC05: Mảng rỗng
    @Test
    public void tc05_mangRong() {
        int[] mang = {};

        assertEquals(0, tb.tinhTrungBinhSoNguyenTo(mang), 0.001);
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            tb.tinhTrungBinhSoNguyenTo(mang);
        });
    }
}