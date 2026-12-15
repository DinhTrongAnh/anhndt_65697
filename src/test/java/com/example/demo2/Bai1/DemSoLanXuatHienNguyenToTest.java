package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class DemSoLanXuatHienNguyenToTest {

    DemSoLanXuatHienNguyenTo ds = new DemSoLanXuatHienNguyenTo();

    // TC01: Số nguyên tố xuất hiện nhiều lần
    @Test
    public void tc01_xuatHienNhieuLan() {
        int[] mang = {2, 3, 5, 3, 7, 3};
        assertEquals(3, ds.demSoLanXuatHien(mang, 3));
    }

    // TC02: Số nguyên tố chỉ xuất hiện một lần
    @Test
    public void tc02_xuatHienMotLan() {
        int[] mang = {2, 3, 5, 7, 11};
        assertEquals(1, ds.demSoLanXuatHien(mang, 7));
    }

    // TC03: Số nguyên tố không xuất hiện
    @Test
    public void tc03_khongXuatHien() {
        int[] mang = {2, 3, 5, 7};
        assertEquals(0, ds.demSoLanXuatHien(mang, 11));
    }

    // TC04: Bỏ qua phần tử ngoài khoảng 1 đến 1000
    @Test
    public void tc04_boQuaPhanTuKhongHopLe() {
        int[] mang = {3, 1001, -3, 3, 2000, 3};
        assertEquals(3, ds.demSoLanXuatHien(mang, 3));
    }

    // TC05: Số cần tìm không phải số nguyên tố
    @Test
    public void tc05_soCanTimKhongNguyenTo() {
        int[] mang = {4, 6, 8, 9, 10};
        assertEquals(0, ds.demSoLanXuatHien(mang, 4));
    }

    // TC06: Mảng null
    @Test
    public void tc06_mangNull() {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            ds.demSoLanXuatHien(mang, 3);
        });
    }
}