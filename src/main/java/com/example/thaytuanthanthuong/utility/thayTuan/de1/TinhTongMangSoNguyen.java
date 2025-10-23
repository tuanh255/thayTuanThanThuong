package com.example.thaytuanthanthuong.utility.thayTuan.de1;

public class TinhTongMangSoNguyen {
    public static int tinhTongMang(int[] arr){
        if(arr == null || arr.length == 0){
            throw new IllegalArgumentException("Mảng không hợp lệ");
        }
        int tong = 0;
        for(int i = 0; i < arr.length; i++){
            tong += arr[i];
        }
        return tong;
    }
}
