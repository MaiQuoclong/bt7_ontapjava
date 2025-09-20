package com.mycompany.bt7_ontapjava;

import java.util.Scanner;

public class HSHocSinh extends Nguoi {
    private Nguoi nguoi;
    private String lop;
    private String khoaHoc;
    private String kyHoc;

    // Constructor mặc định
    public HSHocSinh() {
        super();
    }

    // Constructor đầy đủ tham số
    public HSHocSinh(Nguoi nguoi, String lop, String khoaHoc, String kyHoc) {
        this.nguoi = nguoi;
        this.lop = lop;
        this.khoaHoc = khoaHoc;
        this.kyHoc = kyHoc;
    }

    // Constructor chỉ dùng thông tin kế thừa từ Nguoi + thông tin riêng
    public HSHocSinh(String hoTen, String ngaySinh, String queQuan,
                     String lop, String khoaHoc, String kyHoc) {
        super(); // gọi constructor mặc định Nguoi
        this.nguoi = new Nguoi(); // tạo đối tượng Nguoi để lưu
        this.nguoi = new Nguoi(); 
        // Truyền dữ liệu trực tiếp vào thuộc tính Nguoi
        this.nguoi.nhap();
        this.lop = lop;
        this.khoaHoc = khoaHoc;
        this.kyHoc = kyHoc;
    }

    // Constructor copy
    public HSHocSinh(HSHocSinh other) {
        this.nguoi = other.nguoi;
        this.lop = other.lop;
        this.khoaHoc = other.khoaHoc;
        this.kyHoc = other.kyHoc;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        nguoi = new Nguoi();
        nguoi.nhap();
        System.out.print("Nhap lop: ");
        lop = sc.nextLine();
        System.out.print("Nhap khoa hoc: ");
        khoaHoc = sc.nextLine();
        System.out.print("Nhap ky hoc: ");
        kyHoc = sc.nextLine();
    }

    public void hienThi() {
        nguoi.hienThi();
        System.out.println(", Lop: " + lop + ", Khoa hoc: " + khoaHoc + ", Ky hoc: " + kyHoc);
    }

    public String getNamSinh() {
        if (nguoi.getNgaySinh().length() >= 10) {
            return nguoi.getNgaySinh().substring(6);
        }
        return "";
    }

    public String getQueQuan() {
        return nguoi.getQueQuan();
    }

    public String getLop() {
        return lop;
    }
}
