/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bt7_ontapjava;

import java.util.ArrayList;
import java.util.Scanner;

public class QuanLyHS {
    private ArrayList<HSHocSinh> dsHS = new ArrayList<>();

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so hoc sinh: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin hoc sinh thu " + (i + 1) + ":");
            HSHocSinh hs = new HSHocSinh();
            hs.nhap();
            dsHS.add(hs);
        }
    }

    public void hienThiTatCa() {
        System.out.println("Danh sach hoc sinh:");
        for (HSHocSinh hs : dsHS) {
            hs.hienThi();
        }
    }

    public void hienThi1985ThaiNguyen() {
        System.out.println("Hoc sinh sinh nam 1985 va que Thai Nguyen:");
        for (HSHocSinh hs : dsHS) {
            if (hs.getNamSinh().equals("1985") && hs.getQueQuan().equalsIgnoreCase("Thai Nguyen")) {
                hs.hienThi();
            }
        }
    }

    public void hienThi10A1() {
        System.out.println("Hoc sinh lop 10A1:");
        for (HSHocSinh hs : dsHS) {
            if (hs.getLop().equalsIgnoreCase("10A1")) {
                hs.hienThi();
            }
        }
    }
}
