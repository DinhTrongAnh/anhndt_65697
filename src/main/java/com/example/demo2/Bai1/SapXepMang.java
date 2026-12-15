package com.example.demo2.Bai1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SapXepMang {

    public int[] sapXepTangDan(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        List<Integer> danhSach = new ArrayList<>();

        for (int x : mang) {
            if (x >= 1 && x <= 1000) {
                danhSach.add(x);
            }
        }

        Collections.sort(danhSach);

        int[] ketQua = new int[danhSach.size()];

        for (int i = 0; i < danhSach.size(); i++) {
            ketQua[i] = danhSach.get(i);
        }

        return ketQua;
    }
}