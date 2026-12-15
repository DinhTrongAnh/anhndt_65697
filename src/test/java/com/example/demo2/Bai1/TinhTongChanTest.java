package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TinhTongChanTest {

    TinhTongChan tc = new TinhTongChan();

    // TC01: Tất cả phần tử đều là số chẵn hợp lệ
    @Test
    public void tc01_tatCaSoChan() {
        int[] mang = {2, 4, 6, 8};
        assertEquals(20, tc.tinhTongChan(mang));
    }

    // TC02: Tất cả phần tử đều là số lẻ
    @Test
    public void tc02_tatCaSoLe() {
        int[] mang = {1, 3, 5, 7};
        assertEquals(0, tc.tinhTongChan(mang));
    }

    // TC03: Tất cả phần tử lớn hơn 1000
    @Test
    public void tc03_lonHon1000() {
        int[] mang = {1002, 2000, 3000};
        assertEquals(0, tc.tinhTongChan(mang));
    }

    // TC04: Mảng hỗn hợp
    @Test
    public void tc04_mangHonHop() {
        int[] mang = {-2, 2, 3, 4, 1000, 1002, 5};
        assertEquals(1006, tc.tinhTongChan(mang));
    }

    // TC05: Mảng rỗng
    @Test
    public void tc05_mangRong() {
        int[] mang = {};
        assertEquals(0, tc.tinhTongChan(mang));
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            tc.tinhTongChan(mang);
        });
    }
}