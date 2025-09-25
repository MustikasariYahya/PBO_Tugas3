/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bangun_Ruang;
import Bangun_Datar.Segitiga;
/**
 *
 * @author musti
 */
public class Prisma extends Segitiga{
    private double tinggiPrisma;

    public Prisma(double alas, double tinggi, double sisiA, double sisiB, double sisiC, double tinggiPrisma) {
        super(alas, tinggi, sisiA, sisiB, sisiC);
        this.tinggiPrisma = tinggiPrisma;
    }

    public double hitungLuasPermukaan() {
        return 2 * hitungLuas() + hitungKeliling() * tinggiPrisma;
    }

    public double hitungVolume() {
        return hitungLuas() * tinggiPrisma;
    }
}
