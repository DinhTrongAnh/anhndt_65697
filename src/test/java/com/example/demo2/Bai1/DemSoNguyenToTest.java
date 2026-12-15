package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class DemSoNguyenToTest {

    DemSoNguyenTo d = new DemSoNguyenTo();

    // TC01: Tất cả phần tử là số nguyên tố
    @Test
    public void tc01_tatCaLaSoNguyenTo() {
        int[] mang = {2, 3, 5, 7};

        assertEquals(4, d.demSoNguyenTo(mang));
    }

    // TC02: Không có số nguyên tố
    @Test
    public void tc02_khongCoSoNguyenTo() {
        int[] mang = {1, 4, 6, 8, 9};

        assertEquals(0, d.demSoNguyenTo(mang));
    }

    // TC03: Tất cả phần tử lớn hơn 1000
    @Test
    public void tc03_tatCaLonHon1000() {
        int[] mang = {1001, 2000, 3000};

        assertEquals(0, d.demSoNguyenTo(mang));
    }

    // TC04: Mảng hỗn hợp
    @Test
    public void tc04_mangHonHop() {
        int[] mang = {2, 4, 5, 1001, -3, 7, 1};

        assertEquals(3, d.demSoNguyenTo(mang));
    }

    // TC05: Mảng rỗng
    @Test
    public void tc05_mangRong() {
        int[] mang = {};

        assertEquals(0, d.demSoNguyenTo(mang));
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        assertThrows(IllegalArgumentException.class,
                () -> d.demSoNguyenTo(null));
    }
}