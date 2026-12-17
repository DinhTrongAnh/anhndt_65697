package com.example.demo2.Bai1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class PhanLoaiTamGiacTest {

    @Test
    void threeEqualSides_isEquilateral() {
        assertEquals("Đều", PhanLoaiTamGiac.classify(5, 5, 5));
    }

    @Test
    void exactlyTwoEqualSides_isIsosceles() {
        assertEquals("Cân", PhanLoaiTamGiac.classify(5, 5, 3));
    }

    @Test
    void threeDifferentValidSides_isScalene() {
        assertEquals("Thường", PhanLoaiTamGiac.classify(4, 5, 6));
    }

    @Test
    void violatesTriangleInequality_isNotTriangle() {
        assertEquals("Không phải tam giác",
                PhanLoaiTamGiac.classify(1, 2, 3));
    }

    @Test
    void sideAtLowerBoundary_isAccepted() {
        assertEquals("Không phải tam giác",
                PhanLoaiTamGiac.classify(1, 1, 2));
    }

    @Test
    void sideAtUpperBoundary_isAccepted() {
        assertEquals("Cân", PhanLoaiTamGiac.classify(1000, 1000, 1));
    }

    @Test
    void sideBelowLowerBoundary_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> PhanLoaiTamGiac.classify(0, 5, 5));
    }

    @Test
    void sideAboveUpperBoundary_throwsException() {
        assertThrows(IllegalArgumentException.class,
                () -> PhanLoaiTamGiac.classify(1001, 5, 5));
    }
}