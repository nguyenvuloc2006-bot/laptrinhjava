/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;


public class NhaXuatBanTrongNuoc extends NhaXuatBan {
    private String tinhThanh;
    
    public NhaXuatBanTrongNuoc(){
        super();
    }
    
    public NhaXuatBanTrongNuoc(String maNXB, String tenNXB, String diaChi, String soDienThoai, String tinhThanh){
        super(maNXB, tenNXB, diaChi, soDienThoai);
        this.tinhThanh = tinhThanh;
    }
    
    public void nhap(){
        super.nhap();
        System.out.print("Nhap tinh thanh: ");
        tinhThanh = sc.nextLine();
    }
    
    public void xuat(){
        super.xuat();
        System.out.println("Tinh thanh: " + tinhThanh);
    }
}
