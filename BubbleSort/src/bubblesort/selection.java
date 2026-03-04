package bubblesort;

/**
 *
 * @author Melvina
 */

import java.util.Scanner;
public class selection {
    public static void main(String args[]) {
        int size, i, j, temp;
        Scanner scan = new Scanner(System.in);
        System.out.println("====SELECTION SORT=====");
        System.out.print("Masukkan jumlah angka yang ingin diurutkan : ");
        size = scan.nextInt();
        int arr[] = new int[size];
        System.out.println("Masukkan " + size + " angka :");
        for(i=0; i<size; i++) {
            arr[i] = scan.nextInt();
        }
        for(i=0; i<size; i++) {
            for(j=i+1; j<size; j++) {
                if(arr[i] > arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.print("Hasil Pengurutan Angka : ");
        for(i=0; i<size; i++) {
            System.out.print(arr[i]+ " ");
        }
    }
    
}
