package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class SapXepGiamDanTest {

    SapXepGiamDan sx = new SapXepGiamDan();

    // TC01: Tất cả phần tử hợp lệ
    @Test
    public void tc01_tatCaPhanTuHopLe() {
        int[] mang = {10, 30, 20};
        int[] mongDoi = {30, 20, 10};

        assertArrayEquals(mongDoi, sx.sapXepGiamDan(mang));
    }

    // TC02: Tất cả phần tử nhỏ hơn 1
    @Test
    public void tc02_tatCaPhanTuNhoHon1() {
        int[] mang = {-10, -20, 0};
        int[] mongDoi = {};

        assertArrayEquals(mongDoi, sx.sapXepGiamDan(mang));
    }

    // TC03: Tất cả phần tử lớn hơn 1000
    @Test
    public void tc03_tatCaPhanTuLonHon1000() {
        int[] mang = {1001, 2000, 3000};
        int[] mongDoi = {};

        assertArrayEquals(mongDoi, sx.sapXepGiamDan(mang));
    }

    // TC04: Mảng chứa phần tử hợp lệ và không hợp lệ
    @Test
    public void tc04_mangHonHop() {
        int[] mang = {500, -10, 20, 1001, 10};
        int[] mongDoi = {500, 20, 10};

        assertArrayEquals(mongDoi, sx.sapXepGiamDan(mang));
    }

    // TC05: Mảng rỗng
    @Test
    public void tc05_mangRong() {
        int[] mang = {};
        int[] mongDoi = {};

        assertArrayEquals(mongDoi, sx.sapXepGiamDan(mang));
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        assertThrows(IllegalArgumentException.class,
                () -> sx.sapXepGiamDan(null));
    }
}