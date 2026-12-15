package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TimSoNguyenToLonNhatTest {

    TimSoNguyenToLonNhat tn = new TimSoNguyenToLonNhat();

    // TC01: Mảng có nhiều số nguyên tố
    @Test
    public void tc01_nhieuSoNguyenTo() {
        int[] mang = {2, 3, 5, 7, 11};
        assertEquals(11, tn.timSoNguyenToLonNhat(mang));
    }

    // TC02: Mảng chỉ có hợp số
    @Test
    public void tc02_chiCoHopSo() {
        int[] mang = {4, 6, 8, 9, 10};
        assertEquals(0, tn.timSoNguyenToLonNhat(mang));
    }

    // TC03: Mảng có phần tử lớn hơn 1000
    @Test
    public void tc03_phanTuLonHon1000() {
        int[] mang = {1001, 2000, 3000};
        assertEquals(0, tn.timSoNguyenToLonNhat(mang));
    }

    // TC04: Mảng hỗn hợp
    @Test
    public void tc04_mangHonHop() {
        int[] mang = {-5, 2, 4, 997, 1001, 7, 1};
        assertEquals(997, tn.timSoNguyenToLonNhat(mang));
    }

    // TC05: Mảng rỗng
    @Test
    public void tc05_mangRong() {
        int[] mang = {};
        assertEquals(0, tn.timSoNguyenToLonNhat(mang));
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            tn.timSoNguyenToLonNhat(mang);
        });
    }
}