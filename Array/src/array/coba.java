package array;

/**
 *
 * @author Melvina
 */

import java.util.Scanner;
public class coba {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlahMahasiswa = input.nextInt();

        String[][] mahasiswa = new String[jumlahMahasiswa][3];

        for (int i = 0; i < jumlahMahasiswa; i++) {
            System.out.println("\nData Mahasiswa ke-" + (i + 1));
            System.out.print("Masukkan NIM: ");
            mahasiswa[i][0] = input.next();

            System.out.print("Masukkan Nama: ");
            input.nextLine(); 
            mahasiswa[i][1] = input.nextLine();

            System.out.print("Masukkan Jurusan: ");
            mahasiswa[i][2] = input.nextLine();
        }

        System.out.println("\nData Mahasiswa:");
        System.out.println("NIM\t\tNama\t\tJurusan");
        for (String[] data : mahasiswa) {
            System.out.println(data[0] + "\t" + data[1] + "\t\t" + data[2]);
        }

        input.close();
    }
}
