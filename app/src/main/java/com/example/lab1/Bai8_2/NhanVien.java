package com.example.lab1.Bai8_2;

import java.io.Serializable;

public class NhanVien implements Serializable {
    String ten, gioiTinh, que;
    int hinh;

    public NhanVien(String ten, String gioiTinh, String que, int hinh) {
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.que = que;
        this.hinh = hinh;
    }
}