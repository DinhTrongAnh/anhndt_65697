package com.example.demo2.Bai1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SapXepGiamDan {

    public int[] sapXepGiamDan(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        List<Integer> danhSach = new ArrayList<>();

        for (int x : mang) {
            if (x >= 1 && x <= 1000) {
                danhSach.add(x);
            }
        }

        Collections.sort(danhSach, Collections.reverseOrder());

        int[] ketQua = new int[danhSach.size()];

        for (int i = 0; i < danhSach.size(); i++) {
            ketQua[i] = danhSach.get(i);
        }

        return ketQua;
    }
}