/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uji.coba;

/**
 *
 * @author Melvina
 */
import java.util.Scanner;
public class UjiCoba {
    public static void main(String args[]) {
        Scanner ObjekScanner = new Scanner(System.in);
        
        int panjang;
        int lebar;
        int luas;
        
        System.out.println("Masukkan panjang persegi : ");
        panjang = ObjekScanner.nextInt();
        System.out.println("Masukkan lebar persegu : ");
        lebar = ObjekScanner.nextInt();
        luas = panjang * lebar ;
        System.out.println("Luas persegi : " + luas);
    }
}