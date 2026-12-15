package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TinhTrungBinhMangTest {

    TinhTrungBinhMang tb = new TinhTrungBinhMang();

    @Test
    public void tc01_tatcaphantuhople()
    {
        int[] mang = {10, 20, 30, 40};
        assertEquals(25.0, tb.tinhTrungBinh(mang));
    }

    @Test
    public void tc02_phantunhohon1()
    {
        int[] mang = {-10, -20, 0};
        assertEquals(0.0, tb.tinhTrungBinh(mang));
    }

    @Test
    public void tc03_phantulonhon1000()
    {
        int[] mang = {1001, 2000, 3000};
        assertEquals(0.0, tb.tinhTrungBinh(mang));
    }

    @Test
    public void tc04_manghonhop()
    {
        int[] mang = {-10, 20, 1001, 500, 0};
        assertEquals(260.0, tb.tinhTrungBinh(mang));
    }

    @Test
    public void tc05_mangrong()
    {
        int[] mang = {};
        assertEquals(0.0, tb.tinhTrungBinh(mang));
    }

    @Test
    public void tc06_mangnull()
    {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            tb.tinhTrungBinh(mang);
        });
    }
}