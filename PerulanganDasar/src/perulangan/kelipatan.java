package perulangan;

/**
 *
 * @author Melvina
 */
public class kelipatan {
    public static void main(String[] args) {
        int i = 1;
        
        System.out.println("DO WHILE");
        System.out.println("Bilangan kelipatan 2 antara (0 - 100)");
        System.out.println("============================");

        do {
            System.out.print(" " + i);
            i *= 2;
        } while (i <= 100);
        System.out.println("");
    }
}
