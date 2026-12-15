package com.example.demo2.Bai1;

public class TinhTongDuong {

    public int tinhTongDuong(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        int tong = 0;

        for (int x : mang) {
            if (x >= 1 && x <= 1000) {
                tong += x;
            }
        }

        return tong;
    }
}