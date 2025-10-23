package com.example.thaytuanthanthuong.utility.thayTuan.de1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongMangSoNguyenTest {

    //Phân vùng tương đương
    @Test
    void testMangBinhThuong(){
        int[] mang = {1,2,3,4,5};
        assertEquals(15, TinhTongMangSoNguyen.tinhTongMang(mang));
    }

    @Test
    void testMangCoSoAm(){
        int[] mang = {1,2,3,4,-5};
        assertEquals(5, TinhTongMangSoNguyen.tinhTongMang(mang));
    }
    @Test
    void testMangCo1PhanTu(){
        int[] mang = {1};
        assertEquals(1, TinhTongMangSoNguyen.tinhTongMang(mang));
    }

    //Kiểm thử biên

    @Test
    void testMangRong(){
        int[] mang = {};
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> TinhTongMangSoNguyen.tinhTongMang(mang));
        assertEquals("Mảng không hợp lệ", ex.getMessage());
    }

    @Test
    void testMangNull(){
        int[] mang = null;
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            TinhTongMangSoNguyen.tinhTongMang(mang);
        });
        assertEquals("Mảng không hợp lệ", ex.getMessage());
    }

    @Test
    void testMangGiaTriBien(){
        int[] mang = {Integer.MAX_VALUE, 1};
        assertEquals(Integer.MIN_VALUE, TinhTongMangSoNguyen.tinhTongMang(mang));
    }




}