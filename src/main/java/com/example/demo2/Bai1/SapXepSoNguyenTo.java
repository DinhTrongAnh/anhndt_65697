package com.example.demo2.Bai1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SapXepSoNguyenTo {

    public int[] sapXepSoNguyenTo(int[] mang) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        List<Integer> danhSach = new ArrayList<>();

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