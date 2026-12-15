package com.example.demo2.Bai1;

public class TimSoNguyenToLonNhat {

    public int timSoNguyenToLonNhat(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        int max = 0;

        for (int x : mang) {

            if (x < 2 || x > 1000) {
                continue;
            }

            boolean laNguyenTo = true;

            for (int i = 2; i <= Math.sqrt(x); i++) {

                if (x % i == 0) {
                    laNguyenTo = false;
                    break;
                }
            }

            if (laNguyenTo && x > max) {
                max = x;
            }
        }

        return max;
    }
}