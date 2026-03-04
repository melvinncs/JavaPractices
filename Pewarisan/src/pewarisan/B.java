package pewarisan;

/**
 *
 * @author Melvina
 */
public class B extends A{ //mendeklarasikan class B yang diturunkan
    int z;                // dari class A
    
    void TampilkanJumlah() {
        //subclass dapat mengakses member dari superclass
        System.out.println("Jumlah :" + (x+y+z));
    }
    
}
