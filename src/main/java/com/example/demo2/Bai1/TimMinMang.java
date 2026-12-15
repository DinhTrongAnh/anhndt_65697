package com.example.demo2.Bai1;

public class TimMinMang {

    public int timMin(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        int min = 1001;

        for (int x : mang) {
            if (x >= 1 && x <= 1000) {
                if (x < min) {
                    min = x;
                }
            }
        }

        if (min == 1001) {
            return 0;
        }

        return min;
    }
}