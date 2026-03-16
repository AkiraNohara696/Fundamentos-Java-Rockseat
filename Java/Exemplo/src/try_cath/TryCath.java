package try_cath;

import java.text.NumberFormat;
import java.util.Scanner;

public class TryCath {
    public static void main(String[] args) {

        try {
            Double valor = Double.valueOf("a1.75");
            System.out.println(valor);
        }catch (NumberFormatException ex){
            System.err.println("Número inválido");
        }

    }
}
