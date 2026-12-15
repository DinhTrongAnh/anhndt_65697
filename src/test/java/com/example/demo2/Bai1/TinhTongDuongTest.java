package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TinhTongDuongTest {

    TinhTongDuong td = new TinhTongDuong();

    @Test
    public void tc01_tatcaphantuhople()
    {
        int[] mang = {10, 20, 30, 40};
        assertEquals(100, td.tinhTongDuong(mang));
    }

    @Test
    public void tc02_phantunhohon1()
    {
        int[] mang = {-10, -20, 0};
        assertEquals(0, td.tinhTongDuong(mang));
    }

    @Test
    public void tc03_phantulonhon1000()
    {
        int[] mang = {1001, 2000, 3000};
        assertEquals(0, td.tinhTongDuong(mang));
    }

    @Test
    public void tc04_manghonhop()
    {
        int[] mang = {-10, 20, 0, 1001, 500};
        assertEquals(520, td.tinhTongDuong(mang));
    }

    @Test
    public void tc05_mangrong()
    {
        int[] mang = {};
        assertEquals(0, td.tinhTongDuong(mang));
    }

    @Test
    public void tc06_mangnull()
    {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            td.tinhTongDuong(mang);
        });
    }
}