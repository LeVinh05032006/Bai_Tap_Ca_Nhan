
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vinh
 */
public class SuatChieu implements IRW {
    private String maSuat;  
    private Phim phim; 
    private PhongChieu phongChieu; 
    private LocalDateTime thoiGianChieu; 

    public SuatChieu() { 
    }

    public void nhap(Scanner sc, Phim p, PhongChieu pc) {
        this.phim = p;
        this.phongChieu = pc;
        System.out.print("Nhap Ma suat chieu: ");
        this.maSuat = sc.nextLine();
        System.out.print("Nhap thoi gian chieu (dd/MM/yyyy HH:mm): ");
        String tg = sc.nextLine();
        this.thoiGianChieu = LocalDateTime.parse(tg, DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
    }

    // + Xuat(): void
    public void xuat() { // 
        String tenPhim = (phim != null) ? phim.getTenPhim() : "N/A";
        String maPhong = (phongChieu != null) ? phongChieu.getMaPhong() : "N/A";
        String tgChieu = (thoiGianChieu != null) ? thoiGianChieu.format(DateTimeFormatter.ofPattern("HH:mm dd/MM/yyyy")) : "N/A";
        
        System.out.println("  > Suat " + maSuat + ": Phim '" + tenPhim + "' | Phong " + maPhong + " | Lúc " + tgChieu);
    }

    @Override
    public void readData() { 
    }

    @Override
    public void writeData() { 
    }

    public String getMaSuat() {
        return maSuat;
    }
}
