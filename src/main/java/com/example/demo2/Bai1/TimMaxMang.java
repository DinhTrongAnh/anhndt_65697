package com.example.demo2.Bai1;

public class TimMaxMang {

    public int timMax(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        int max = 0;

        for (int x : mang) {
            if (x >= 1 && x <= 1000) {
                if (x > max) {
                    max = x;
                }
            }
        }

        return max;
    }
}