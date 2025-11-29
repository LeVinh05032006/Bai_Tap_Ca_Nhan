
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vinh
 */
public class PhimNguoiLon extends Phim {
    private int gioiHanTuoi;        
    private boolean canhBao; 

    public PhimNguoiLon() { 
        super();
    }
    
    public PhimNguoiLon(String tenPhim, String theLoai, int thoiLuong, int gioiHanTuoi, boolean canhBao) {
        super(tenPhim, theLoai, thoiLuong);
        this.gioiHanTuoi = gioiHanTuoi;
        this.canhBao = canhBao;
    }

    @Override
    public void nhap() { 
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- NHAP THONG TIN PHIM NGUOI LON ---");
        super.nhapThongTin(sc); 

        System.out.print("Nhap gioi han tuoi: ");
        gioiHanTuoi = Integer.parseInt(sc.nextLine());

        System.out.print("Canh bao noi dung (true/false): ");
        canhBao = Boolean.parseBoolean(sc.nextLine());
    }

    @Override
    public void hienThiThongTinChiTiet() { 
        super.hienThiThongTin(); 
        System.out.println("Gioi han tuoi: " + gioiHanTuoi + "+");
        System.out.println("Canh bao noi dung: " + (canhBao ? "co" : "Khong"));
    }
}
