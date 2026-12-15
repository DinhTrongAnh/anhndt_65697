package com.example.demo2.Bai1;

public class KiemTraSoNguyenTo {

    public boolean kiemTra(int n) {

        if (n < 2 || n > 1000) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }

        return true;
    }
}