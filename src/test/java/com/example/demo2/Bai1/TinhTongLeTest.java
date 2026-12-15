package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class TinhTongLeTest {

    TinhTongLe tl = new TinhTongLe();

    // TC01: Tất cả phần tử đều là số lẻ hợp lệ
    @Test
    public void tc01_tatCaSoLe() {
        int[] mang = {1, 3, 5, 7};
        assertEquals(16, tl.tinhTongLe(mang));
    }

    // TC02: Tất cả phần tử đều là số chẵn
    @Test
    public void tc02_tatCaSoChan() {
        int[] mang = {2, 4, 6, 8};
        assertEquals(0, tl.tinhTongLe(mang));
    }

    // TC03: Tất cả phần tử lớn hơn 1000
    @Test
    public void tc03_lonHon1000() {
        int[] mang = {1001, 2001, 3001};
        assertEquals(0, tl.tinhTongLe(mang));
    }

    // TC04: Mảng hỗn hợp
    @Test
    public void tc04_mangHonHop() {
        int[] mang = {-3, 1, 2, 5, 999, 1001, 1000};
        assertEquals(1005, tl.tinhTongLe(mang));
    }

    // TC05: Mảng rỗng
    @Test
    public void tc05_mangRong() {
        int[] mang = {};
        assertEquals(0, tl.tinhTongLe(mang));
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            tl.tinhTongLe(mang);
        });
    }
}