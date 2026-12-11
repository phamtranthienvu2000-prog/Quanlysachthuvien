package com.vu.quanlythuvien;

public class Main {

    public static void main(String[] args) {

        Sach[] dsSach = new Sach[4];

        dsSach[0] = new SachGiaoKhoa(
                "SGK01", "Toan 1", 15000, 10);

        dsSach[1] = new SachGiaoKhoa(
                "SGK02", "Van 1", 20000, 5);

        dsSach[2] = new SachThamKhao(
                "STK01", "Lap trinh Java", 50000, 3);

        dsSach[3] = new SachThamKhao(
                "STK02", "Co so du lieu", 60000, 2);

        double tongTien = 0;

        System.out.println("===== DANH SACH SACH =====");

        for (int i = 0; i < dsSach.length; i++) {

            dsSach[i].hienThi();

            System.out.println("--------------------");

            tongTien += dsSach[i].tinhThanhTien();
        }

        System.out.println("TONG TIEN TAT CA SACH: "
                + tongTien);
    }
}