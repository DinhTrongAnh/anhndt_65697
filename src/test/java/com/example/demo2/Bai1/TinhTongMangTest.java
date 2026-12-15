package com.example.demo2.Bai1;
import static org.junit.jupiter.api.Assertions.*;   // lấy tất cả hàm assert
import org.junit.jupiter.api.Test;
public class TinhTongMangTest {
    TinhTongMang tm = new TinhTongMang();

    @Test
    public void tc01_phantuhople()
    {
        int [] mang={20,30,50};
        assertEquals(100,tm.tinhTong(mang));
    }

    @Test
    public void tc02_phantunhohon1()
    {
        int [] mang={-20,-30,-50};
        assertEquals(0,tm.tinhTong(mang));
    }

    @Test
    public void tc03_phantulonhon1000()
    {
        int [] mang={2000,3000,5000};
        assertEquals(0,tm.tinhTong(mang));
    }
    @Test
    public void tc04_phantuhonhop()
    {
        int [] mang={-20,30,5000};
        assertEquals(30,tm.tinhTong(mang));
    }
    @Test
    public void tc05_mangrong()
    {
        int [] mang={};
        assertEquals(0,tm.tinhTong(mang));
    }
}