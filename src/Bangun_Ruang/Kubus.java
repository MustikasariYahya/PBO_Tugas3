/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Bangun_Ruang;
import Bangun_Datar.Persegi;
/**
 *
 * @author musti
 */
public class Kubus extends Persegi {
    public Kubus(double sisi) {
        super(sisi);
    }

    public double hitungLuasPermukaan() {
        return 6 * hitungLuas();
    }

    public double hitungVolume() {
        return getSisi() * getSisi() * getSisi();
    }
}
