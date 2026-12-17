package com.example.demo2.Bai2;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CauThuServiceTest {
    private CauThuService service;

    @BeforeEach
    void setUp() {
        service = new CauThuService();
    }

    private CauThu taoCauThu(int soAo) {
        return new CauThu("CT01", "Nguyen Van A", 20, soAo, "Tien dao");
    }

    @Test
    void themThanhCongVoiSoAoNhoNhat() {
        service.them(taoCauThu(1));

        assertEquals(1, service.getDanhSachCauThu().size());
        assertEquals(1, service.getDanhSachCauThu().get(0).getSoAo());
    }

    @Test
    void themThanhCongVoiSoAoLonNhat() {
        service.them(taoCauThu(99));

        assertEquals(1, service.getDanhSachCauThu().size());
        assertEquals(99, service.getDanhSachCauThu().get(0).getSoAo());
    }

    @Test
    void themThanhCongVoiSoAoNamTrongKhoang() {
        service.them(taoCauThu(50));

        assertEquals(1, service.getDanhSachCauThu().size());
        assertEquals(50, service.getDanhSachCauThu().get(0).getSoAo());
    }

    @Test
    void khongThemKhiSoAoBangKhong() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.them(taoCauThu(0))
        );

        assertTrue(service.getDanhSachCauThu().isEmpty());
    }

    @Test
    void khongThemKhiSoAoNhoHonKhong() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.them(taoCauThu(-1))
        );

        assertTrue(service.getDanhSachCauThu().isEmpty());
    }

    @Test
    void khongThemKhiSoAoLonHon99() {
        assertThrows(
                IllegalArgumentException.class,
                () -> service.them(taoCauThu(100))
        );

        assertTrue(service.getDanhSachCauThu().isEmpty());
    }
}