import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vinh
 */
public class QuanLyPhim implements IRW {
    private final List<Phim> danhSachPhim;

    public QuanLyPhim() {  
        this.danhSachPhim = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
    }

    public void nhap() { 
        System.out.println("Bat dau nhap danh sach Phim...");
    }
    
    public void xuat() { 
        System.out.println("\n--- DANH SACH TAT CA PHIM ---");
        if (danhSachPhim.isEmpty()) {
            System.out.println("Danh sach phim trong.");
            return;
        }
        for (Phim phim : danhSachPhim) {
            phim.hienThiThongTinChiTiet();
            System.out.println("-------------------------");
        }
    }

    public void themPhim(Phim p) { 
        danhSachPhim.add(p);
        System.out.println("Da them phim: " + p.getTenPhim());
    }
    
    public void xoaPhim(String tenPhim) {  
        boolean removed = danhSachPhim.removeIf(p -> p.getTenPhim().equalsIgnoreCase(tenPhim));
        if (removed) {
            System.out.println("Da xoa phim co ten: " + tenPhim);
        } else {
            System.out.println("Khong tim thay phim co ten: " + tenPhim + " de xoa.");
        }
    }

    public List<Phim> timKiemPhim(String tuKhoa) { 
        System.out.println("\n--- KET QUA TIM KIEM CHO: '" + tuKhoa + "' ---");
        List<Phim> ketQua = danhSachPhim.stream()
            .filter(p -> p.getTenPhim().toLowerCase().contains(tuKhoa.toLowerCase()))
            .collect(Collectors.toList());
        
        if (ketQua.isEmpty()) {
            System.out.println("Khong tim thay phim nao.");
        } else {
            for (Phim p : ketQua) {
                p.hienThiThongTinChiTiet();
                System.out.println("-------------------------");
            }
        }
        return ketQua;
    }
    
    public void hienThiMenu() { 
        System.out.println("\n===== QUAN LY RAP CHIEU PHIM =====");
        System.out.println("1. Them Phim moi");
        System.out.println("2. Hien thi danh sach Phim");
        System.out.println("3. Tim kiem Phim");
        System.out.println("4. Xoa Phim");
        System.out.println("5. Doc du lieu tu file");
        System.out.println("6. Ghi du lieu ra file");
        System.out.println("0. Thoat"); 
        System.out.print("Chon chuc nang: ");
    }
    
    @Override
    public void readData() {
        System.out.println("Doc du lieu Danh Sach Phim tu file " + IRW.FILENAME + "...");
    }

    @Override
    public void writeData() { 
        System.out.println("Ghi du lieu Danh Sach Phim ra file " + IRW.FILENAME + "...");
    }
}