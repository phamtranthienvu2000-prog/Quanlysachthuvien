package com.vu.quanlythuvien;

public class SachGiaoKhoa extends Sach {

    public SachGiaoKhoa(String maSach, String tenSach,
                        double donGia, int soLuong) {
        super(maSach, tenSach, donGia, soLuong);
    }

    @Override
    public double tinhThanhTien() {
        return donGia * soLuong;
    }
}