package com.example.demo2.Bai1;

public class KiemTraMangHopLe {

    public boolean kiemTra(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        for (int x : mang) {
            if (x < 1 || x > 1000) {
                return false;
            }
        }

        return true;
    }
}