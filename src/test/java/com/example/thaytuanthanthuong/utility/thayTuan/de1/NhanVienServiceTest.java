package com.example.thaytuanthanthuong.utility.thayTuan.de1;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class NhanVienServiceTest {

    public static NhanVien nhanVien;
    public static NhanVienService nhanVienService;
    @BeforeAll
    static void setUp() {nhanVienService = new NhanVienService();}
    @AfterAll
    static void tearDown() {nhanVienService = null;}

    //Thêm nhân viên mới
    @Test
    void themHopLe(){
        NhanVien nv = new NhanVien("NV02", "Nguyen Van A", 20, 3000d, "QTKS");
        nhanVienService.addNV(nv);
        assertEquals(1, nhanVienService.getAll().size());
    }
    @Test
    void tuongDuong_LuongVuotQua100(){
        NhanVien nv = new NhanVien("NV02", "Nguyen Van A", 20, 100003000d, "QTKS");
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,()->nhanVienService.addNV(nv));
        assertEquals("Lương phải nằm trong khoản từ 0 đến 100 triệu đồng", ex.getMessage());
    }
    @Test
    void tuongDuong_luongAm(){
        NhanVien nv = new NhanVien("NV02", "Nguyen Van A", 20, -100003000d, "QTKS");
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,()->nhanVienService.addNV(nv));
        assertEquals("Lương phải nằm trong khoản từ 0 đến 100 triệu đồng", ex.getMessage());
    }

    @Test
    void test_maNVRong(){
        NhanVien nv = new NhanVien("", "Nguyen Van A", 20, 100003000d, "QTKS");
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,()->nhanVienService.addNV(nv));
        assertEquals("Các thuộc tính không được để trống", ex.getMessage());
    }
    @Test
    void test_tenNVRong(){
        NhanVien nv = new NhanVien("NV02", "", 20, 100003000d, "QTKS");
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,()->nhanVienService.addNV(nv));
        assertEquals("Các thuộc tính không được để trống", ex.getMessage());
    }

    @Test
    void test_phongBanRong(){
        NhanVien nv = new NhanVien("NV02", "Nguyen Van A", 20, 100003000d, "");
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,()->nhanVienService.addNV(nv));
        assertEquals("Các thuộc tính không được để trống", ex.getMessage());
    }

    //Sửa
    @Test
    void test_suaLuongHopLe(){
        nhanVien = new NhanVien("NV01", "lê Tú Anh", 18, 8000d, "CNTT");
        nhanVienService.updateNV(nhanVien);
        assertEquals(8000d, nhanVienService.nhanVien.getLuong());
    }


}