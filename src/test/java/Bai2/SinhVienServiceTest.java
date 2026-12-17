package Bai2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {
    SinhVienService service;

    @BeforeEach
    public void setUp() {
        service = new SinhVienService();
        service.them(new SinhVien("SV001", "Nguyen Van A", 20, 7.5f, 4, "UDPM"));
    }

    @Test
    public void tc01_suaHopLe() {
        service.sua(new SinhVien("SV001", "Nguyen Van B", 21, 9.5f, 5, "PTPM"));
        assertEquals(9.5f, service.timTheoMa("SV001").getDiemTrungBinh());
    }

    @Test
    public void tc02_bienDuoiDiem_0() {
        service.sua(new SinhVien("SV001", "Nguyen Van A", 20, 0.0f, 4, "UDPM"));
        assertEquals(0.0f, service.timTheoMa("SV001").getDiemTrungBinh());
    }

    @Test
    public void tc03_bienTrenDiem_10() {
        service.sua(new SinhVien("SV001", "Nguyen Van A", 20, 10.0f, 4, "UDPM"));
        assertEquals(10.0f, service.timTheoMa("SV001").getDiemTrungBinh());
    }

    @Test
    public void tc04_diemAm() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, -0.1f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void tc05_diemLonHon10() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 10.1f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void tc06_tenTrong() {
        SinhVien sv = new SinhVien("SV001", "", 20, 8.0f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void tc07_maSVTrong() {
        SinhVien sv = new SinhVien("", "Nguyen Van A", 20, 8.0f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void tc08_chuyenNganhTrong() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 20, 8.0f, 4, "   ");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void tc09_tuoiKhongHopLe() {
        SinhVien sv = new SinhVien("SV001", "Nguyen Van A", 0, 8.0f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void tc10_khongTimThayMaSV() {
        SinhVien sv = new SinhVien("SV999", "Nguyen Van A", 20, 8.0f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void tc11_doiTuongNull() {
        assertThrows(IllegalArgumentException.class, () -> service.sua(null));
    }
}
