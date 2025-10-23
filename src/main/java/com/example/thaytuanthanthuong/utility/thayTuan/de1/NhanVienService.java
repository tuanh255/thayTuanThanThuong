package com.example.thaytuanthanthuong.utility.thayTuan.de1;

import org.apache.commons.compress.utils.Lists;

import java.util.ArrayList;
import java.util.List;

public class NhanVienService {
    public List<NhanVien> danhSach = new ArrayList<>();
    public NhanVien nhanVien = new NhanVien("NV01", "lê Tú Anh", 18, 4000d, "CNTT");

    public List<NhanVien> getAll(){return danhSach;}

    public void addNV(NhanVien newNhanVien){
        if (newNhanVien == null)
            throw new IllegalArgumentException("Đối tượng nhân viên không được rỗng");
        if(newNhanVien.getMaNV() == null || newNhanVien.getMaNV().trim().isEmpty()
                || newNhanVien.getTenNV() == null || newNhanVien.getTenNV().trim().isEmpty()
                || newNhanVien.getPhongban() == null || newNhanVien.getPhongban().trim().isEmpty()
                || newNhanVien.getTuoi() == null || newNhanVien.getLuong() == null)
            throw new IllegalArgumentException("Các thuộc tính không được để trống");
        if(newNhanVien.getLuong() < 0 || newNhanVien.getLuong() > 100_000_000)
            throw new IllegalArgumentException("Lương phải nằm trong khoản từ 0 đến 100 triệu đồng");
        danhSach.add(newNhanVien);
    }
    public void updateNV(NhanVien newNhanVien) {
        if (newNhanVien == null)
            throw new IllegalArgumentException("Đối tượng nhân viên không được rỗng");
        if(newNhanVien.getMaNV() == null || newNhanVien.getMaNV().trim().isEmpty()
        || newNhanVien.getTenNV() == null || newNhanVien.getTenNV().trim().isEmpty()
        || newNhanVien.getPhongban() == null || newNhanVien.getPhongban().trim().isEmpty()
        || newNhanVien.getTuoi() == null || newNhanVien.getLuong() == null)
            throw new IllegalArgumentException("Các thuộc tính không được để trống");
        if(newNhanVien.getLuong() < 0 || newNhanVien.getLuong() > 100_000_000)
            throw new IllegalArgumentException("Lương phải nằm trong khoản từ 0 đến 100 triệu đồng");
            nhanVien.setMaNV(newNhanVien.getMaNV());
            nhanVien.setTenNV(newNhanVien.getTenNV());
            nhanVien.setTuoi(newNhanVien.getTuoi());
            nhanVien.setLuong(newNhanVien.getLuong());
            nhanVien.setPhongban(newNhanVien.getPhongban());
    }
}
