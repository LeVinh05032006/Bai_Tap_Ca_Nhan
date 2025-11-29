import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vinh
 */
public class PhimTreEm extends Phim {
    private boolean phuDeTiengAnh; 
    private int doTuoiPhuHop;       
    private String noiDungGiaoDuc;   

    public PhimTreEm() {  
        super();
    }

    public PhimTreEm(String tenPhim, String theLoai, int thoiLuong, boolean phuDeTiengAnh, int doTuoiPhuHop, String noiDungGiaoDuc) {
        super(tenPhim, theLoai, thoiLuong);
        this.phuDeTiengAnh = phuDeTiengAnh;
        this.doTuoiPhuHop = doTuoiPhuHop;
        this.noiDungGiaoDuc = noiDungGiaoDuc;
    }

    @Override
    public void nhap() { 
        Scanner sc = new Scanner(System.in);
        System.out.println("\n--- NHAP THONG TIN PHIM TRE EM ---");
        super.nhapThongTin(sc); 

        System.out.print("Phu de tieng Anh (true/false): ");
        phuDeTiengAnh = Boolean.parseBoolean(sc.nextLine());

        System.out.print("Do tuoi phu hop: ");
        doTuoiPhuHop = Integer.parseInt(sc.nextLine());

        System.out.print("Noi dung giao duc: ");
        noiDungGiaoDuc = sc.nextLine();
    }

    @Override
    public void hienThiThongTinChiTiet() { 
        super.hienThiThongTin(); 
        System.out.println("Phu de tieng Anh: " + (phuDeTiengAnh ? "Co" : "Khong"));
        System.out.println("Do tuoi phu hop: " + doTuoiPhuHop + "+");
        System.out.println("Noi dung giao duc: " + noiDungGiaoDuc);
    }
}
