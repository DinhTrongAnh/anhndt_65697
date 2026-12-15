package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class SapXepSoNguyenToTest {

    SapXepSoNguyenTo sx = new SapXepSoNguyenTo();

    // TC01: Mảng có nhiều số nguyên tố chưa được sắp xếp
    @Test
    public void tc01_nhieuSoNguyenTo() {
        int[] mang = {7, 3, 11, 2, 5};
        int[] mongDoi = {2, 3, 5, 7, 11};

        assertArrayEquals(mongDoi, sx.sapXepSoNguyenTo(mang));
    }

    // TC02: Mảng có cả số nguyên tố và hợp số
    @Test
    public void tc02_mangHonHop() {
        int[] mang = {9, 5, 4, 2, 8, 3};
        int[] mongDoi = {2, 3, 5};

        assertArrayEquals(mongDoi, sx.sapXepSoNguyenTo(mang));
    }

    // TC03: Mảng chỉ có phần tử ngoài giới hạn
    @Test
    public void tc03_phanTuNgoaiGioiHan() {
        int[] mang = {-5, 1001, 2000, 3000};
        int[] mongDoi = {};

        assertArrayEquals(mongDoi, sx.sapXepSoNguyenTo(mang));
    }

    // TC04: Mảng có số nguyên tố trùng nhau
    @Test
    public void tc04_soNguyenToTrungNhau() {
        int[] mang = {7, 3, 7, 2, 3, 5};
        int[] mongDoi = {2, 3, 3, 5, 7, 7};

        assertArrayEquals(mongDoi, sx.sapXepSoNguyenTo(mang));
    }

    // TC05: Mảng rỗng
    @Test
    public void tc05_mangRong() {
        int[] mang = {};
        int[] mongDoi = {};

        assertArrayEquals(mongDoi, sx.sapXepSoNguyenTo(mang));
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            sx.sapXepSoNguyenTo(mang);
        });
    }
}