package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class LocSoNguyenToTest {

    LocSoNguyenTo ln = new LocSoNguyenTo();

    // TC01: Tất cả phần tử đều là số nguyên tố
    @Test
    public void tc01_tatCaLaSoNguyenTo() {
        int[] mang = {2, 3, 5, 7};
        int[] mongDoi = {2, 3, 5, 7};

        assertArrayEquals(mongDoi, ln.locSoNguyenTo(mang));
    }

    // TC02: Không có số nguyên tố
    @Test
    public void tc02_khongCoSoNguyenTo() {
        int[] mang = {1, 4, 6, 8, 9};
        int[] mongDoi = {};

        assertArrayEquals(mongDoi, ln.locSoNguyenTo(mang));
    }

    // TC03: Tất cả phần tử lớn hơn 1000
    @Test
    public void tc03_tatCaLonHon1000() {
        int[] mang = {1001, 2000, 3000};
        int[] mongDoi = {};

        assertArrayEquals(mongDoi, ln.locSoNguyenTo(mang));
    }

    // TC04: Mảng hỗn hợp
    @Test
    public void tc04_mangHonHop() {
        int[] mang = {-3, 2, 4, 5, 1001, 7, 1};
        int[] mongDoi = {2, 5, 7};

        assertArrayEquals(mongDoi, ln.locSoNguyenTo(mang));
    }

    // TC05: Mảng rỗng
    @Test
    public void tc05_mangRong() {
        int[] mang = {};
        int[] mongDoi = {};

        assertArrayEquals(mongDoi, ln.locSoNguyenTo(mang));
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            ln.locSoNguyenTo(mang);
        });
    }
}