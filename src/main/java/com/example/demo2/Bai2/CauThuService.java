package com.example.demo2.Bai2;

import java.util.ArrayList;
import java.util.List;

public class CauThuService {
    private final List<CauThu> danhSachCauThu = new ArrayList<>();

    public void them(CauThu cauThu) {
        if (cauThu == null) {
            throw new IllegalArgumentException("Cầu thủ không được để trống");
        }

        if (cauThu.getSoAo() < 1 || cauThu.getSoAo() > 99) {
            throw new IllegalArgumentException("Số áo phải từ 1 đến 99");
        }

        boolean maDaTonTai = danhSachCauThu.stream()
                .anyMatch(ct -> ct.getMaCT().equals(cauThu.getMaCT()));

        if (maDaTonTai) {
            throw new IllegalArgumentException("Mã cầu thủ đã tồn tại");
        }

        danhSachCauThu.add(cauThu);
    }

    public List<CauThu> getDanhSachCauThu() {
        return new ArrayList<>(danhSachCauThu);
    }
}