package perulangan;

/**
 *
 * @author Melvina
 */
public class tugas2 {
    public static void main(String[] args) {
        System.out.println("Segitiga Terbalik");
        for (int i = 9; i >= 0 ; i--)  {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
    }
    
}
