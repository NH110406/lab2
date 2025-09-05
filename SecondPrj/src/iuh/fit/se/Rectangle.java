package iuh.fit.se;

/**
 * @description:  This class represents a bank with many bank accounts
 * @author:  Nguyen Quoc Huy
 * @version: 1.0
 * @created: 2-Sep-2025 2:35:50 PM
 */

import java.util.Scanner;

public class Rectangle {
    private double chieuDai;
    private double chieuRong;

    public Rectangle(double chieuDai, double chieuRong) {
        this.chieuDai = chieuDai;
        this.chieuRong = chieuRong;
    }

    public double tinhChuVi() {
        return 2 * (chieuDai + chieuRong);
    }

    public double tinhDienTich() {
        return chieuDai * chieuRong;
    }

    @Override
    public String toString() {
        return "Hinh chu nhat [Chieu dai = " + chieuDai +
               ", Chieu rong = " + chieuRong +
               ", Chu vi = " + tinhChuVi() +
               ", Dien tich = " + tinhDienTich() + "]";
    }

    public static void main(String[] args) {
        Scanner nhap = new Scanner(System.in);

        System.out.print("Nhap chieu dai: ");
        double chieuDai = nhap.nextDouble();

        System.out.print("Nhap chieu rong: ");
        double chieuRong = nhap.nextDouble();

        Rectangle hcn = new Rectangle(chieuDai, chieuRong);

        System.out.println("Chu vi: " + hcn.tinhChuVi());
        System.out.println("Dien tich: " + hcn.tinhDienTich());
        System.out.println(hcn.toString());

        nhap.close();
    }
}
