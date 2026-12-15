package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class TimKiemPhanTuTest {

    TimKiemPhanTu tk = new TimKiemPhanTu();

    @Test
    public void tc01_phantucotrongmang()
    {
        int[] mang = {10, 20, 30, 40};
        assertTrue(tk.timKiem(mang, 20));
    }

    @Test
    public void tc02_phantukhongcotrongmang()
    {
        int[] mang = {10, 20, 30, 40};
        assertFalse(tk.timKiem(mang, 50));
    }

    @Test
    public void tc03_giatrinhohon1()
    {
        int[] mang = {10, 20, 30};
        assertFalse(tk.timKiem(mang, 0));
    }

    @Test
    public void tc04_giatrilonhon1000()
    {
        int[] mang = {10, 20, 30};
        assertFalse(tk.timKiem(mang, 1001));
    }

    @Test
    public void tc05_mangrong()
    {
        int[] mang = {};
        assertFalse(tk.timKiem(mang, 20));
    }

    @Test
    public void tc06_mangnull()
    {
        int[] mang = null;

        assertThrows(IllegalArgumentException.class, () -> {
            tk.timKiem(mang, 20);
        });
    }
}