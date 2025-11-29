import java.time.LocalDateTime;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vinh
 */
public class Ve {
    private String maVe; 
    private double giaTien; 
    private String trangThai; 
    private final LocalDateTime thoiGianMua;  
    private SuatChieu suatChieu; 

    public Ve() { 
        this.thoiGianMua = LocalDateTime.now();
    }

    public void nhap(Scanner sc, SuatChieu scieu) { 
        this.suatChieu = scieu;
        System.out.print("Nhap ma ve: ");
        this.maVe = sc.nextLine();
        System.out.print("Nhap gia tien: ");
        this.giaTien = Double.parseDouble(sc.nextLine());
        this.trangThai = "Da ban"; 
    }

    public void xuat() { 
        String maSuat = (suatChieu != null) ? suatChieu.getMaSuat() : "N/A";
        
        System.out.println("Vé " + maVe + " | Gia: " + giaTien + " | Trang thai: " + trangThai);
        System.out.println("  > Suat chieu: " + maSuat + " | Thoi gian mua: " + thoiGianMua);
    }
}
