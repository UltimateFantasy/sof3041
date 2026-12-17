package Bai2;

import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> danhSach = new ArrayList<>();

    public void them(SinhVien sv) {
        validate(sv);
        if (timTheoMa(sv.getMaSV()) != null) {
            throw new IllegalArgumentException("Mã SV đã tồn tại");
        }
        danhSach.add(sv);
    }

    public SinhVien timTheoMa(String maSV) {
        if (maSV == null) {
            return null;
        }
        for (SinhVien sv : danhSach) {
            if (sv.getMaSV().equals(maSV)) {
                return sv;
            }
        }
        return null;
    }

    public void sua(SinhVien svMoi) {
        validate(svMoi);
        SinhVien svCu = timTheoMa(svMoi.getMaSV());
        if (svCu == null) {
            throw new IllegalArgumentException("Không tìm thấy sinh viên cần sửa");
        }
        svCu.setTen(svMoi.getTen());
        svCu.setTuoi(svMoi.getTuoi());
        svCu.setDiemTrungBinh(svMoi.getDiemTrungBinh());
        svCu.setKyHoc(svMoi.getKyHoc());
        svCu.setChuyenNganh(svMoi.getChuyenNganh());
    }

    private void validate(SinhVien sv) {
        if (sv == null) {
            throw new IllegalArgumentException("Đối tượng không được null");
        }
        if (sv.getMaSV() == null || sv.getMaSV().trim().isEmpty()) {
            throw new IllegalArgumentException("Mã SV không được trống");
        }
        if (sv.getTen() == null || sv.getTen().trim().isEmpty()) {
            throw new IllegalArgumentException("Tên không được trống");
        }
        if (sv.getTuoi() <= 0) {
            throw new IllegalArgumentException("Tuổi phải lớn hơn 0");
        }
        if (sv.getKyHoc() <= 0) {
            throw new IllegalArgumentException("Kỳ học phải lớn hơn 0");
        }
        if (sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty()) {
            throw new IllegalArgumentException("Chuyên ngành không được trống");
        }
        if (sv.getDiemTrungBinh() < 0 || sv.getDiemTrungBinh() > 10) {
            throw new IllegalArgumentException("Điểm phải nằm trong khoảng 0 - 10");
        }
    }
}
