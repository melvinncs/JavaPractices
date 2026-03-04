package perulangan;

/**
 *
 * @author Melvina
 */

import java.util.Scanner;
public class genap {
    public static void main(String[] args) {
        Scanner genap = new Scanner(System.in);

        System.out.print("Masukkan batas awal: ");
        int awal = genap.nextInt();

        System.out.print("Masukkan batas akhir: ");
        int akhir = genap.nextInt();

        System.out.println("Bilangan genap dari " + awal + " hingga " + akhir + " adalah:");

        for (int i = awal; i <= akhir; i++) {
            if (i % 2 == 0) {
                System.out.print(" " +i);
            }
        }
        System.out.println(" ");
    }
}
