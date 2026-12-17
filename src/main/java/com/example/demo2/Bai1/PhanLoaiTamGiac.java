package com.example.demo2.Bai1;

public class PhanLoaiTamGiac {
    public static String classify(int a, int b, int c) {
        if (!isInRange(a) || !isInRange(b) || !isInRange(c)) {
            throw new IllegalArgumentException(
                    "Mỗi cạnh phải nằm trong khoảng 1 đến 1000"
            );
        }

        // Dùng long để phép cộng không bị tràn số.
        if ((long) a + b <= c
                || (long) a + c <= b
                || (long) b + c <= a) {
            return "Không phải tam giác";
        }

        if (a == b && b == c) {
            return "Đều";
        }

        if (a == b || a == c || b == c) {
            return "Cân";
        }

        return "Thường";
    }

    private static boolean isInRange(int side) {
        return side >= 1 && side <= 1000;
    }
}