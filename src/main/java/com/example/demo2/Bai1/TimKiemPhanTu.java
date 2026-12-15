package com.example.demo2.Bai1;

public class TimKiemPhanTu {

    public boolean timKiem(int[] mang, int giaTri) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        if (giaTri < 1 || giaTri > 1000) {
            return false;
        }

        for (int x : mang) {
            if (x >= 1 && x <= 1000 && x == giaTri) {
                return true;
            }
        }

        return false;
    }
}