package com.example.demo2.Bai1;

public class DemPhanTuHopLe {

    public int demPhanTu(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        int dem = 0;

        for (int x : mang) {
            if (x >= 1 && x <= 1000) {
                dem++;
            }
        }

        return dem;
    }
}