/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

import java.util.Scanner;


public abstract class NhaXuatBan {
    protected String maNXB;
    protected String tenNXB;
    protected String diaChi;
    protected String soDienThoai;
    
    protected static final Scanner sc =
            new Scanner(System.in);
    
    public NhaXuatBan(){   
    }
    
    public NhaXuatBan(String maNXB, String tenNXB, String diaChi, String soDienThoai){
        this.maNXB = maNXB;
        this.tenNXB = tenNXB;
        this.diaChi = diaChi;
        this.soDienThoai = soDienThoai;
    }
    
    public void nhap(){
        System.out.print("Nhap ma NXB: ");
        maNXB = sc.nextLine();
        System.out.print("Nhap ten NXB: ");
        tenNXB = sc.nextLine();
        System.out.print("Nhap dia chi: ");
        diaChi = sc.nextLine();
        System.out.print("Nhap SDT: ");
        soDienThoai = sc.nextLine();
    }
    
    public void xuat(){
        System.out.println("Ma NXB: " + maNXB);
        System.out.println("Ten NXB: " + tenNXB);
        System.out.println("Dia chi: " + diaChi);
        System.out.println("SDT: " + soDienThoai);
    }
}
