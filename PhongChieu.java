import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vinh
 */
public class PhongChieu {
    private String maPhong; 
    private String loaiPhong; 
    private String soGhe; 
    private final List<Ghe> danhSachGhe; 

    public PhongChieu() {  
        this.danhSachGhe = new ArrayList<>();
    }

    public void nhap(Scanner sc) { 
        System.out.print("Nhap ma phong: ");
        this.maPhong = sc.nextLine();
        System.out.print("Nhap loai phong: ");
        this.loaiPhong = sc.nextLine();
        System.out.print("Nhap tong so ghe: ");
        this.soGhe = sc.nextLine();
        
        danhSachGhe.add(new Ghe("A1", "don"));
        danhSachGhe.add(new Ghe("B1", "doi"));
    }

    public void xuat() { 
        System.out.println("Phong: " + maPhong + " - Loai: " + loaiPhong + " - Tong ghe: " + soGhe);
        System.out.println("  > Chi tiet ghe:");
        for (Ghe ghe : danhSachGhe) {
            ghe.xuat();
        }
    }
    
    public String getMaPhong() {
        return maPhong;
    }
}
