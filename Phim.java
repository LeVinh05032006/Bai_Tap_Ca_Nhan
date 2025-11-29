/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/**
 *
 * @author vinh
 */
public abstract class Phim {
    protected String tenPhim; 
    protected String theLoai; 
    protected int thoiLuong; 
    protected List<SuatChieu> danhSachSuat;  

    public Phim() { 
        this.danhSachSuat = new ArrayList<>();
    }

    public Phim(String tenPhim, String theLoai, int thoiLuong) {
        this.tenPhim = tenPhim;
        this.theLoai = theLoai;
        this.thoiLuong = thoiLuong;
        this.danhSachSuat = new ArrayList<>();
    }

    public void nhapThongTin(Scanner sc) {
        System.out.print("Nhap ten phim: ");
        tenPhim = sc.nextLine();
        System.out.print("Nhap the loai: ");
        theLoai = sc.nextLine();
        System.out.print("Nhap thoi luong (phut): ");
        thoiLuong = Integer.parseInt(sc.nextLine());
    }

    // Phương thức Xuat thông tin chung (Tương đương + Xuat(): void )
    public void hienThiThongTin() { 
        System.out.println("Ten phim: " + tenPhim);
        System.out.println("The loai: " + theLoai);
        System.out.println("Thoi luong: " + thoiLuong + " phut");
        System.out.println("So suat chieu: " + danhSachSuat.size());
    }
    
    public abstract void nhap(); 
    public abstract void hienThiThongTinChiTiet();

    public String getTenPhim() {
        return tenPhim; 
    }
    public void setTenPhim(String tenPhim) {
        this.tenPhim = tenPhim;
    }
    public int getThoiLuong() {
        return thoiLuong;
    }
    public List<SuatChieu> getDanhSachSuat() {
        return danhSachSuat;
    }

    void setTheLoai(String theLoaiMoi) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}