/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vinh
 */
public class Ghe {
    private String soGhe; 
    private String loaiGhe; 

    public Ghe() {
    } 
    public Ghe(String soGhe, String loaiGhe) {
        this.soGhe = soGhe;
        this.loaiGhe = loaiGhe;
    }
    
    public void nhap() { 
    }

    public void xuat() { 
        System.out.println("Ghe " + soGhe + " (" + loaiGhe + ")");
    }
    
    public String getSoGhe() {
        return soGhe;
    }
}
