package classes_essenciais;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ClassesEssenciaisBigDecimal {
    public static void main(String[] args) {

        //Forma de calculo avançado normalmente usado
/*
        BigDecimal zero = BigDecimal.ZERO;
        BigDecimal resultado = zero.add(new BigDecimal("100"));
        resultado = resultado.subtract(new BigDecimal("27.75"));
*/

/*
        BigDecimal divisor = BigDecimal.valueOf(14);
        BigDecimal resultado = BigDecimal.TEN.divide(divisor, 2, RoundingMode.HALF_EVEN);

        System.out.println(resultado);
*/

        BigDecimal precoLitro = BigDecimal.valueOf(5.799);
        BigDecimal litrosUtilizados = BigDecimal.valueOf(21.752);
        BigDecimal valorPagar = litrosUtilizados.multiply(precoLitro)/*.setScale(2, RoundingMode.HALF_EVEN)*/;
        System.out.println(valorPagar);

        //half_up, se ele terminar em 5 ou mais arrrendonda para cima, se for abaixo de 5 arrendonda para baixo
        /*
        Exemplos:
        2.5 → 3
        2.4 → 2
        3.5 → 4
         */

        //half_down, se ele terminar em 5 ou menos arrrendonda para baixo, se for acima de 5 arrendonda para cima
        /*
        Exemplos:
        2.5 → 2
        2.6 → 3
        3.5 → 3
         */

        //half_even(arrendodamento bancario), ele arrrendonda para o numero par mais proximo
        /*
        Exemplos:

        2.5 → 2 (2 é par)
        3.5 → 4 (4 é par)
        4.5 → 4 (4 é par)
        5.5 → 6 (6 é par)
        */

        BigDecimal valorPagarArredondado = valorPagar.setScale(2, RoundingMode.HALF_EVEN);
        System.out.println(valorPagarArredondado);


    }
}
