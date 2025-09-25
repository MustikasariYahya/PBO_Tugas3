/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bangun_Ruang;
import Bangun_Datar.Lingkaran;
/**
 *
 * @author musti
 */
public class Tabung extends Lingkaran {
    private double tinggi;

    public Tabung(double jariJari, double tinggi) {
        super(jariJari);
        this.tinggi = tinggi;
    }

    public double hitungLuasPermukaan() {
        return 2 * hitungLuas() + hitungKeliling() * tinggi;
    }

    public double hitungVolume() {
        return hitungLuas() * tinggi;
    }
}
