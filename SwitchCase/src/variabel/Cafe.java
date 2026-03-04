package variabel;

/**
 *
 * @author Melvina
 */

import java.util.Scanner;
public class Cafe {
    public static void main(String[] args) {
        String name, menu="";
        int angka;
        Scanner s = new Scanner(System.in);
        
        System.out.println("CAFE CERIA");
        System.out.println("ANEKA MINUMAN");
        System.out.println("------------------");
        System.out.println("SPECIAL MENU");
        System.out.println("1. Soft Drinks");
        System.out.println("2. Mix Juice");
        System.out.println("3. Nescafe");
        System.out.println("4. Soda Milk");
        System.out.println("5. Tea");
        System.out.print("Masukkan nama pembeli = ");
        name = s.nextLine();
        System.out.print("Silahkan masukkan pilihan anda = ");
        angka = s.nextInt();
        switch (angka) {
            case 1:
                menu = "Soft Drinks";
                break;
            case 2:
                menu = "Mix Juice";
                break;
            case 3: 
                menu = "Nescafe";
                break;
            case 4:
                menu = "Soda Milk";
                break;
            case 5:
                menu = "Tea";
                break;
            default:
                System.out.println("anda belum memilih");
        }
        System.out.println("Minuman yang anda pesan adalah "+menu);
        System.out.println("Pesanan anda akan segera kami antar");
        System.out.println("Terima kasih "+name+"telah berkunjung di Cafe Ceria");
    }
}
