package com.example.demo2.Bai1;

public class TinhTongChan {

    public int tinhTongChan(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        int tong = 0;

        for (int x : mang) {

            if (x >= 1 && x <= 1000 && x % 2 == 0) {
                tong += x;
            }
        }

        return tong;
    }
}