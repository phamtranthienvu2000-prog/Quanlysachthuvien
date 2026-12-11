package com.vu.quanlythuvien;

public class SachThamKhao extends Sach {

    public SachThamKhao(String maSach, String tenSach,
                        double donGia, int soLuong) {
        super(maSach, tenSach, donGia, soLuong);
    }

    @Override
    public double tinhThanhTien() {
        return donGia * soLuong;
    }
}