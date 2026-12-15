package com.example.demo2.Bai1;

public class TinhTongSoNguyenTo {

    public int tinhTongSoNguyenTo(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        int tong = 0;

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

            if (laNguyenTo) {
                tong += x;
            }
        }

        return tong;
    }
}