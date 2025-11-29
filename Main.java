import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vinh
 */
public class Main {
    public static void main(String[] args) {
        QuanLyPhim quanLy = new QuanLyPhim();
        try (Scanner sc = new Scanner(System.in)) {
            int luaChon;
            
            PhongChieu phong01 = new PhongChieu();
            phong01.nhap(sc);
            
            Phim phimTE = new PhimTreEm();
            phimTE.nhap();
            
            SuatChieu scieu01 = new SuatChieu();
            scieu01.nhap(sc, phimTE, phong01);
            phimTE.getDanhSachSuat().add(scieu01);
            
            quanLy.themPhim(phimTE);
            
            do {
                quanLy.hienThiMenu();
                if (sc.hasNextInt()) {
                    luaChon = sc.nextInt();
                    sc.nextLine();
                } 
                else 
                {
                    System.out.println("Lua chon khong hop le. Vui long nhap so.");
                    sc.nextLine();
                    luaChon = -1;
                    continue;
                }
                
                switch (luaChon) {
                    case 1 -> {
                        System.out.println("Chon phim muon them (1: Tre Em, 2: Nguoi Lon): ");
                        int loai = sc.nextInt();
                        sc.nextLine();
                        Phim p = null;
                        if (loai == 1) {
                            p = new PhimTreEm();
                        } else if (loai == 2) {
                            p = new PhimNguoiLon();
                        }
                        if (p != null) {
                            p.nhap();
                            quanLy.themPhim(p);
                        }
                    }
                    case 2 -> quanLy.xuat();
                    case 3 -> {
                        System.out.print("Nhap tu khoa tim kiem (vd: ten phim): ");
                        String tuKhoa = sc.nextLine();
                        quanLy.timKiemPhim(tuKhoa);
                    }
                    case 4 -> {
                        System.out.print("Nhap ten phim muon xoa: ");
                        String tenXoa = sc.nextLine();
                        quanLy.xoaPhim(tenXoa);
                    }
                    case 5 -> quanLy.readData();
                    case 6 -> quanLy.writeData();
                    case 0 -> System.out.println("Ket thuc!");
                    default -> System.out.println("Lua chon khong hop le.");
                }
            } while (luaChon != 0);
        }
    }
}
