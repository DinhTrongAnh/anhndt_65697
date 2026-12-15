package com.example.demo2.Bai1;

public class DemSoLanXuatHienNguyenTo {

    public int demSoLanXuatHien(int[] mang, int soCanTim) {

        if (mang == null) {
            throw new IllegalArgumentException("Mảng không được null");
        }

        if (soCanTim < 2 || soCanTim > 1000) {
            return 0;
        }

        boolean laNguyenTo = true;

        for (int i = 2; i <= Math.sqrt(soCanTim); i++) {
            if (soCanTim % i == 0) {
                laNguyenTo = false;
                break;
            }
        }

        if (!laNguyenTo) {
            return 0;
        }

        int dem = 0;

        for (int x : mang) {
            if (x >= 1 && x <= 1000 && x == soCanTim) {
                dem++;
            }
        }

        return dem;
    }
}