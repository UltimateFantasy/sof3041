package Bai2;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> list = new ArrayList<>();

    public void them(SinhVien sv) {
        list.add(sv);
    }

    public SinhVien timTheoMa(String maSV) {
        for (SinhVien sv : list) {
            if (sv.getMaSV().equals(maSV)) {
                return sv;
            }
        }
        return null;
    }

    public void sua(SinhVien svMoi) {
        if (svMoi == null
                || svMoi.getMaSV() == null || svMoi.getMaSV().trim().isEmpty()
                || svMoi.getTen() == null || svMoi.getTen().trim().isEmpty()
                || svMoi.getChuyenNganh() == null || svMoi.getChuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Cac truong khong duoc de trong");
        }
        if (svMoi.getDiemTrungBinh() < 0 || svMoi.getDiemTrungBinh() > 10) {
            throw new IllegalArgumentException("Diem phai tu 0 den 10");
        }
        SinhVien svCu = timTheoMa(svMoi.getMaSV());
        if (svCu == null) {
            throw new IllegalArgumentException("Khong tim thay sinh vien");
        }
        svCu.setTen(svMoi.getTen());
        svCu.setTuoi(svMoi.getTuoi());
        svCu.setDiemTrungBinh(svMoi.getDiemTrungBinh());
        svCu.setKyHoc(svMoi.getKyHoc());
        svCu.setChuyenNganh(svMoi.getChuyenNganh());
    }
}
