package com.example.demo2.Bai2.SinhVien1;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<Sinhvien> danhsach = new ArrayList<>();

    public void them(Sinhvien sv){
        if(sv==null){
            throw new IllegalArgumentException("Sinh viên không được null");
        }
        if(sv.getMaSV()==null || sv.getMaSV().trim().isEmpty()){
            throw new IllegalArgumentException("Mã SV không được trống");
        }
        if(sv.getTen()==null || sv.getTen().trim().isEmpty()){
            throw new IllegalArgumentException("Tên SV không được trống");
        }
        if(sv.getchuyenNganh()==null || sv.getchuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Chuyên ngành không được trống");
        }

        if(sv.getTuoi()<18 || sv.getTuoi()>60){
            throw new IllegalArgumentException("Tuổi phải từ 18 - 60");
        }

        if(sv.getdiemTrungBinh()<0 || sv.getdiemTrungBinh()>10){
            throw new IllegalArgumentException("Điểm phải từ 0 - 10");
        }

        if(sv.getKyHoc()<1 || sv.getKyHoc()>12){
            throw new IllegalArgumentException("Kỳ học phải từ 1 - 12");
        }

        if(timtheoma(sv.getMaSV()) != null){
            throw new IllegalArgumentException("Mã sinh viên đã tồn tại");
        }

        danhsach.add(sv);
    }

    public Sinhvien timtheoma(String maSV){
        if(maSV == null || maSV.trim().isEmpty()){
            throw new IllegalArgumentException("Mã sinh viên không được để trống");
        }

        for(Sinhvien sv : danhsach){
            if(sv.getMaSV().equals(maSV)){
                return sv;
            }
        }

        return null;
    }

    public List<Sinhvien> timTheoTen(String ten){
        if(ten == null || ten.trim().isEmpty()){
            throw new IllegalArgumentException("Tên sinh viên không được để trống");
        }

        List<Sinhvien> ketQua = new ArrayList<>();

        for(Sinhvien sv : danhsach){
            if(sv.getTen().equalsIgnoreCase(ten)){
                ketQua.add(sv);
            }
        }

        return ketQua;
    }

    public List<Sinhvien> timTheoChuyenNganh(String chuyenNganh){
        if(chuyenNganh == null || chuyenNganh.trim().isEmpty()){
            throw new IllegalArgumentException("Chuyên ngành không được để trống");
        }

        List<Sinhvien> ketQua = new ArrayList<>();

        for(Sinhvien sv : danhsach){
            if(sv.getchuyenNganh().equalsIgnoreCase(chuyenNganh)){
                ketQua.add(sv);
            }
        }

        return ketQua;
    }

    public List<Sinhvien> timTheoKhoangDiem(float diemMin, float diemMax){

        if(diemMin < 0 || diemMax > 10 || diemMin > diemMax){
            throw new IllegalArgumentException("Khoảng điểm không hợp lệ");
        }

        List<Sinhvien> ketQua = new ArrayList<>();

        for(Sinhvien sv : danhsach){
            if(sv.getdiemTrungBinh() >= diemMin &&
                    sv.getdiemTrungBinh() <= diemMax){
                ketQua.add(sv);
            }
        }

        return ketQua;
    }

    public List<Sinhvien> timTheoKhoangTuoi(int tuoiMin, int tuoiMax){

        if(tuoiMin < 18 || tuoiMax > 60 || tuoiMin > tuoiMax){
            throw new IllegalArgumentException("Khoảng tuổi không hợp lệ");
        }

        List<Sinhvien> ketQua = new ArrayList<>();

        for(Sinhvien sv : danhsach){
            if(sv.getTuoi() >= tuoiMin && sv.getTuoi() <= tuoiMax){
                ketQua.add(sv);
            }
        }

        return ketQua;
    }

    public List<Sinhvien> timTheoKyHoc(int kyHoc){

        if(kyHoc < 1 || kyHoc > 12){
            throw new IllegalArgumentException("Kỳ học phải từ 1 - 12");
        }

        List<Sinhvien> ketQua = new ArrayList<>();

        for(Sinhvien sv : danhsach){
            if(sv.getKyHoc() == kyHoc){
                ketQua.add(sv);
            }
        }

        return ketQua;
    }

    public List<Sinhvien> timTheoDiem(float diem){

        if(diem < 0 || diem > 10){
            throw new IllegalArgumentException("Điểm phải từ 0 - 10");
        }

        List<Sinhvien> ketQua = new ArrayList<>();

        for(Sinhvien sv : danhsach){
            if(sv.getdiemTrungBinh() == diem){
                ketQua.add(sv);
            }
        }

        return ketQua;
    }



    public void sua(Sinhvien svMoi) {
        if (svMoi == null) {
            throw new IllegalArgumentException("Sinh viên không được null");
        }

        if (svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã SV không được trống");
        }

        if (svMoi.getTen() == null || svMoi.getTen().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên SV không được trống");
        }

        if (svMoi.getchuyenNganh() == null || svMoi.getchuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Chuyên ngành không được trống");
        }

        if (svMoi.getTuoi() < 18 || svMoi.getTuoi() > 60) {
            throw new IllegalArgumentException("Tuổi phải từ 18 - 60");
        }

        if (svMoi.getdiemTrungBinh() < 0 || svMoi.getdiemTrungBinh() > 10) {
            throw new IllegalArgumentException("Điểm phải từ 0 - 10");
        }

        if (svMoi.getKyHoc() < 1 || svMoi.getKyHoc() > 12) {
            throw new IllegalArgumentException("Kỳ học phải từ 1 - 12");
        }

        Sinhvien svCu = timtheoma(svMoi.getMaSV());

        if (svCu == null) {
            throw new IllegalArgumentException("Không tìm thấy sinh viên cần sửa");
        }

        svCu.setten(svMoi.getTen());
        svCu.setTuoi(svMoi.getTuoi());
        svCu.setDiemTrungBinh(svMoi.getdiemTrungBinh());
        svCu.setchuyenNganh(svMoi.getchuyenNganh());
        svCu.setKyHoc(svMoi.getKyHoc());
    }


    public void xoa(String maSV){
        if(maSV == null || maSV.trim().isEmpty()){
            throw new IllegalArgumentException("Mã sinh viên không được để trống");
        }

        Sinhvien sv = timtheoma(maSV);

        if(sv == null){
            throw new IllegalArgumentException("Không tìm thấy sinh viên");
        }

        danhsach.remove(sv);
    }

    public List<Sinhvien> sapXepTheoDiem(String thuTu){

        if(thuTu == null ||
                (!thuTu.equalsIgnoreCase("ASC") &&
                        !thuTu.equalsIgnoreCase("DESC"))){
            throw new IllegalArgumentException("Thứ tự sắp xếp không hợp lệ");
        }

        List<Sinhvien> ketQua = new ArrayList<>(danhsach);

        if(thuTu.equalsIgnoreCase("ASC")){
            ketQua.sort((a,b) ->
                    Float.compare(a.getdiemTrungBinh(),b.getdiemTrungBinh()));
        }else{
            ketQua.sort((a,b) ->
                    Float.compare(b.getdiemTrungBinh(),a.getdiemTrungBinh()));
        }

        return ketQua;
    }

    public List<Sinhvien> sapXepTheoTuoi(String thuTu){

        if(thuTu == null ||
                (!thuTu.equalsIgnoreCase("ASC") &&
                        !thuTu.equalsIgnoreCase("DESC"))){
            throw new IllegalArgumentException("Thứ tự sắp xếp không hợp lệ");
        }

        List<Sinhvien> ketQua = new ArrayList<>(danhsach);

        if(thuTu.equalsIgnoreCase("ASC")){
            ketQua.sort((a,b) ->
                    Integer.compare(a.getTuoi(),b.getTuoi()));
        }else{
            ketQua.sort((a,b) ->
                    Integer.compare(b.getTuoi(),a.getTuoi()));
        }

        return ketQua;
    }

    public List<Sinhvien> sapXepTheoKyHoc(String thuTu) {
        if (thuTu == null ||
                (!thuTu.equalsIgnoreCase("ASC") &&
                        !thuTu.equalsIgnoreCase("DESC"))) {
            throw new IllegalArgumentException("Thứ tự sắp xếp không hợp lệ");
        }

        List<Sinhvien> ketQua = new ArrayList<>(danhsach);

        if (thuTu.equalsIgnoreCase("ASC")) {
            ketQua.sort((a, b) -> Integer.compare(a.getKyHoc(), b.getKyHoc()));
        } else {
            ketQua.sort((a, b) -> Integer.compare(b.getKyHoc(), a.getKyHoc()));
        }

        return ketQua;
    }

}
