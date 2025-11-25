/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dasarjava;

import java.util.Scanner;
/**
 *
 * @author lenovo
 */
public class DasarJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        String nama;
        double uts;
        double uas;
        double hasil;
        
        System.out.println("--Program Hitung Nilai--");
        System.out.println("Masukkan Nama: ");
        nama= input.nextLine();
        
        System.out.println("Masukkan Nilai UTS (Bobot 60%): ");
        uts = input.nextDouble();
        
        System.out.println("Masukkan Nilai UAS (Bobot 40%): ");
        uas = input.nextDouble();
        
        hasil = (uts * 0.6) + (uas * 0.4);
        
        System.out.println("\n Hasil Perhitungan ");
        System.out.println("Nama Mahasiswa: " + nama);
        System.out.println("Hasil Akhir: " + hasil);
 
    }
    
}
