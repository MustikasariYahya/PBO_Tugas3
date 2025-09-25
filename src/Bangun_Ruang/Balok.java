/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bangun_Ruang;
import Bangun_Datar.PersegiPanjang;
/**
 *
 * @author musti
 */
public class Balok extends PersegiPanjang {
    private double tinggi;

    public Balok(double panjang, double lebar, double tinggi) {
        super(panjang, lebar);
        this.tinggi = tinggi;
    }

    public double hitungLuasPermukaan() {
        return 2 * (hitungLuas() + getPanjang() * tinggi + getLebar() * tinggi);
    }

    public double hitungVolume() {
        return hitungLuas() * tinggi;
    }
}
