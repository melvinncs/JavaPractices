package array;

/**
 *
 * @author Melvina
 */

import java.util.Scanner;
import java.util.Random;
public class tugas5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan jumlah deret: ");
        int jumlahDeret = input.nextInt();
        
        int[] deret = new int[jumlahDeret];        
        Random random = new Random();
        for (int i = 0; i < jumlahDeret; i++) {
            deret[i] = random.nextInt(100); 
        }

        System.out.println("Deretan array acak: ");
        for (int i = 0; i < jumlahDeret; i++) {
            System.out.print(deret[i] + " ");
        }
    }
}
