package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class KiemTraSoNguyenToTest {

    KiemTraSoNguyenTo kt = new KiemTraSoNguyenTo();

    // TC01: Số nguyên tố
    @Test
    public void tc01_soNguyenTo() {
        assertTrue(kt.kiemTra(7));
    }

    // TC02: Số hợp số
    @Test
    public void tc02_soHopSo() {
        assertFalse(kt.kiemTra(8));
    }

    // TC03: Số nhỏ hơn 1
    @Test
    public void tc03_soNhoHon1() {
        assertFalse(kt.kiemTra(-5));
    }

    // TC04: Số lớn hơn 1000
    @Test
    public void tc04_soLonHon1000() {
        assertFalse(kt.kiemTra(1001));
    }

    // TC05: Số 1
    @Test
    public void tc05_soBang1() {
        assertFalse(kt.kiemTra(1));
    }

    // TC06: Số nguyên tố lớn nhất trong ví dụ kiểm thử
    @Test
    public void tc06_soNguyenToLon() {
        assertTrue(kt.kiemTra(997));
    }
}