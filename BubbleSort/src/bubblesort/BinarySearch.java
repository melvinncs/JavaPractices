package bubblesort;

/**
 *
 * @author Melvina
 */

public class BinarySearch {
    public static void main(String[] args) {
        BinarySearch biner = new BinarySearch();
        int i, x, hasil;
        boolean ketemu;
        int data[] = {2, 6, 14, 17, 23, 30, 33, 38, 39, 45, 65, 78, 90};
        x = 23;
        hasil = biner.search(data, x, 0, data.length - 1);
        if (hasil >= 0) {
            System.out.println("angka " + x + " ketemu pada posisi ke- " + (hasil + 1));
        } else {
            System.out.println("angka " + x + " tidak ditemukan");
        }
    }
    public int search(int b[], int dicari, int lo, int hi) {
        int i, mid;
        while (lo <+ hi) {
            mid = (lo + hi) / 2;
            if (dicari == b[mid]) {
                return mid;
            } else if (dicari < b[mid]) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return - 1;
    }  
}
