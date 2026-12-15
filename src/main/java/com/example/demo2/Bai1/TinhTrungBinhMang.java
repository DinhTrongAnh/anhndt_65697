package com.example.demo2.Bai1;

public class TinhTrungBinhMang {

    public double tinhTrungBinh(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        int tong = 0;
        int dem = 0;

        for (int x : mang) {
            if (x >= 1 && x <= 1000) {
                tong += x;
                dem++;
            }
        }

        if (dem == 0) {
            return 0;
        }

        return (double) tong / dem;
    }
}