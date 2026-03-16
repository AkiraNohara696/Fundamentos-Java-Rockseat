package try_cath;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.ParseException;

public class ExemploExcecao {
    public static void main(String[] args) {
    try {
        DecimalFormat df = new DecimalFormat();
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setDecimalSeparator(',');
        symbols.setGroupingSeparator('.');
        df.setDecimalFormatSymbols(symbols);

        //Exceções que tem Exceptions, são exceções que tem que ser tratadas
        //Exceções que tem RunTimeExceptions, tem que ser testado para validar se precisa ser tratada
        Number valor = df.parse("1,75");
        System.out.println(valor.doubleValue());

    }catch (ParseException e){
        System.out.println("Número invalido");
    }
    }
}
