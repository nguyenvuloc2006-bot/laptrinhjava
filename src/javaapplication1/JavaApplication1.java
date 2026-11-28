/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author sinhvien
 */
public class JavaApplication1 {
    public static void main(String[] args) {
        NhaXuatBan nxb1 = new NhaXuatBanTrongNuoc();
        NhaXuatBan nxb2 = new NhaXuatBanNuocNgoai();
        System.out.println("Nhap NXB trong nuoc");
        nxb1.nhap();
        System.out.println("Nhap NXB nuoc ngoai");
        nxb2.nhap();
        System.out.println("Thong tin NXB trong nuoc");
        nxb1.xuat();
        System.out.println("Thong tin NXB nuoc ngoai");
        nxb2.xuat();
    }
    
}
