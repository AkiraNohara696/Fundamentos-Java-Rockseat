package Exemplos;

/**
 * Calculado Simples
 * @author Marcos Augusto da S.V Franco
 */

public class Calculadora {

    //Como nome explicitado, ja fica bem documentado, mas quando usado em mais de uma classe em metodo
    //Fica mais dificil de saber para que será usado e podemos subrir essa necessidade com as tags

    /**
     * Calculado Simples
     * @author Marcos Augusto da S.V Franco
     *
     * @param dividendo Número que será dividido
     * @param divisor   Número que irá dividir o dividendo
     * @return          O resultado da divisão entre o dividendo e o divisor
     * @throws java.lang.ArithmeticException em caso de passar o divisor igual a zero 0;
     */

     Integer dividir(Integer dividendo, Integer divisor ){
         return dividendo / divisor;
     }

}
