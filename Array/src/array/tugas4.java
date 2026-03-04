package array;

/**
 *
 * @author Melvina
 */
public class tugas4 {
    public static void main(String[] args) {
        String[] nama = {"Melvina", "Citra", "Saqina"};
        String namaLengkap = " ";
        
        for (String kata : nama) {
            namaLengkap += kata + " ";
        }
        System.out.println("Nama : " + namaLengkap.trim());
    }
    
}
