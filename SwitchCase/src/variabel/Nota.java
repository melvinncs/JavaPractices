package variabel;

/**
 *
 * @author Melvina
 */

import java.util.Scanner;
public class Nota {
    public static void main(String[] args) {
        String name;
        int harga, jumlah=0, bonus=0;
        Scanner si = new Scanner(System.in);
        System.out.println("---------------------------");
        System.out.println("Kharisma Agung Plaza <KAP>");
        System.out.println("Promo belanja berhadiah");
        System.out.println("Khusus Pembelian 5 Barang Pertama");
        System.out.println("Dengan Harga minimum Rp.. 10000,00");
        System.out.print("Masukkan Nama Pembeli : ");
        name = si.nextLine();
        for (int i = 0; i < 5; i++) {
            System.out.print("Masukkan Harga barang ke - "+(i+1)+" = ");
            harga = si.nextInt();
            if(harga>=10000) {
                bonus +=1;
            }
            //jumlah semua harga
            jumlah += harga;
        }
        System.out.println("total harga pembelian atas nama "+name+" adalah Rp. "+jumlah);
        if(bonus==5) {
            System.out.println("Selamat....");
            System.out.println("Anda mendapatkan hadiah 1 buah mug cantik");
        }else{
            
        }
        System.out.println("---------------------------");
        System.out.println("Terima Kasih ");
        System.out.println("Anda sudah belanja di Kharisma Agung Plaza");
    }
}   
          