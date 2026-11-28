/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;


public class NhaXuatBanNuocNgoai extends NhaXuatBan {
    private String quocGia;
    private String ngonNgu;
    
    public NhaXuatBanNuocNgoai(){
        super();
    }
    
    public NhaXuatBanNuocNgoai(String maNXB, String tenNXB, String diaChi, String soDienThoai, String quocGia, String ngonNgu){
        super(maNXB, tenNXB, diaChi, soDienThoai);
        this.quocGia = quocGia;
        this.ngonNgu = ngonNgu;
    }
    
    public void nhap(){
        super.nhap();
        System.out.print("Nhap quoc gia: ");
        quocGia = sc.nextLine();
        System.out.print("Nhap ngon ngu: ");
        ngonNgu = sc.nextLine();
    }
    
    public void xuat(){
        super.xuat();
        System.out.println("Quoc gia: " + quocGia);
        System.out.println("Ngon ngu: " + ngonNgu);
    }
}
