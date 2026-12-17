package Bai2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SinhVienServiceTest {
    private SinhVienService service;

    @BeforeEach
    public void setUp() {
        service = new SinhVienService();
        service.them(new SinhVien("SV01", "Nguyen Van A", 20, 7.5f, 4, "UDPM"));
    }

    @Test
    public void suaHopLe() {
        service.sua(new SinhVien("SV01", "Nguyen Van B", 21, 8.5f, 5, "PTPM"));
        assertEquals(8.5f, service.timTheoMa("SV01").getDiemTrungBinh());
    }

    @Test
    public void bienDuoiDiem0() {
        service.sua(new SinhVien("SV01", "Nguyen Van A", 20, 0f, 4, "UDPM"));
        assertEquals(0f, service.timTheoMa("SV01").getDiemTrungBinh());
    }

    @Test
    public void bienTrenDiem10() {
        service.sua(new SinhVien("SV01", "Nguyen Van A", 20, 10f, 4, "UDPM"));
        assertEquals(10f, service.timTheoMa("SV01").getDiemTrungBinh());
    }

    @Test
    public void diemNhoHon0() {
        SinhVien sv = new SinhVien("SV01", "Nguyen Van A", 20, -0.1f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void diemLonHon10() {
        SinhVien sv = new SinhVien("SV01", "Nguyen Van A", 20, 10.1f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void maSVTrong() {
        SinhVien sv = new SinhVien("", "Nguyen Van A", 20, 8f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void tenTrong() {
        SinhVien sv = new SinhVien("SV01", "", 20, 8f, 4, "UDPM");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }

    @Test
    public void chuyenNganhTrong() {
        SinhVien sv = new SinhVien("SV01", "Nguyen Van A", 20, 8f, 4, "");
        assertThrows(IllegalArgumentException.class, () -> service.sua(sv));
    }
}
