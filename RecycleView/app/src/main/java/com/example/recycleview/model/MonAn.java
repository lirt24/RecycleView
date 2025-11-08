package com.example.recycleview.model;

public class MonAn {
    private String tenMon;
    private String moTa;
    private String giaTien;

    public MonAn(String tenMon, String moTa, String giaTien) {
        this.tenMon = tenMon;
        this.moTa = moTa;
        this.giaTien = giaTien;
    }

    public String getTenMon() {
        return tenMon;
    }

    public String getMoTa() {
        return moTa;
    }

    public String getGiaTien() {
        return giaTien;
    }
}
