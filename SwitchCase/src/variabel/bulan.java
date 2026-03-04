package variabel;

/**
 *
 * @author Melvina
 */

import java.util.Scanner;
public class bulan {
    public static void main(String[] args) {
        int jumlahHari;
        Scanner b = new Scanner(System.in);
        
        System.out.print("Masukkan nama bulan pada tahun 2024 : ");
        jumlahHari = b.nextInt();
        
        switch(jumlahHari) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                jumlahHari = 31;
                break;
            case 4: case 6: case 9: case 11:
                jumlahHari = 30;
                break;
            case 2: 
                jumlahHari = 29;
                break;
            default:
            System.out.println("Tidak ada bulan yang anda pilih");
            return;
        }
        System.out.println("Jumlah hari adalah " +jumlahHari);
                
        
    }
    
    
}
