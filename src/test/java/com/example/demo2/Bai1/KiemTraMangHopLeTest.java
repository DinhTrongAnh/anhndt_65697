package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class KiemTraMangHopLeTest {

    KiemTraMangHopLe khl = new KiemTraMangHopLe();

    @Test
    public void tc01_tatcaphantuhople()
    {
        int[] mang = {10, 20, 30, 1000};
        assertTrue(khl.kiemTra(mang));
    }

    @Test
    public void tc02_phantunhohon1()
    {
        int[] mang = {-10, 0, 20};
        assertFalse(khl.kiemTra(mang));
    }

    @Test
    public void tc03_phantulonhon1000()
    {
        int[] mang = {10, 20, 1001};
        assertFalse(khl.kiemTra(mang));
    }

    @Test
    public void tc04_manghonhop()
    {
        int[] mang = {10, 20, -5, 500, 1001};
        assertFalse(khl.kiemTra(mang));
    }

    @Test
    public void tc05_mangrong()
    {
        int[] mang = {};
        assertTrue(khl.kiemTra(mang));
    }

    @Test
    public void tc06_mangnull()
    {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            khl.kiemTra(mang);
        });
    }
}