/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bangun;
import Bangun_Datar.*;
import Bangun_Ruang.*;
/**
 *
 * @author musti
 */
public class Bangun {
    public static void main(String[] args) {
        System.out.println("=== Bangun Datar ===");
        Persegi persegi = new Persegi(5);
        System.out.println("Persegi - Keliling: " + persegi.hitungKeliling());
        System.out.println("Persegi - Luas: " + persegi.hitungLuas());

        PersegiPanjang pp = new PersegiPanjang(6, 4);
        System.out.println("Persegi Panjang - Keliling: " + pp.hitungKeliling());
        System.out.println("Persegi Panjang - Luas: " + pp.hitungLuas());

        Segitiga sg = new Segitiga(4, 3, 5, 4, 3);
        System.out.println("Segitiga - Keliling: " + sg.hitungKeliling());
        System.out.println("Segitiga - Luas: " + sg.hitungLuas());

        Lingkaran lk = new Lingkaran(7);
        System.out.println("Lingkaran - Keliling: " + lk.hitungKeliling());
        System.out.println("Lingkaran - Luas: " + lk.hitungLuas());

        System.out.println("\n=== Bangun Ruang (inherit Bangun Datar) ===");
        Balok balok = new Balok(6, 4, 5);
        System.out.println("Balok - Luas Permukaan: " + balok.hitungLuasPermukaan());
        System.out.println("Balok - Volume: " + balok.hitungVolume());

        Kubus kubus = new Kubus(5);
        System.out.println("Kubus - Luas Permukaan: " + kubus.hitungLuasPermukaan());
        System.out.println("Kubus - Volume: " + kubus.hitungVolume());

        Tabung tabung = new Tabung(7, 10);
        System.out.println("Tabung - Luas Permukaan: " + tabung.hitungLuasPermukaan());
        System.out.println("Tabung - Volume: " + tabung.hitungVolume());

        Prisma prisma = new Prisma(4, 3, 5, 4, 3, 10);
        System.out.println("Prisma Segitiga - Luas Permukaan: " + prisma.hitungLuasPermukaan());
        System.out.println("Prisma Segitiga - Volume: " + prisma.hitungVolume());
    }
}
