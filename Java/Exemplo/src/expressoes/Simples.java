package expressoes;

import java.time.LocalDate;
import java.util.Date;

public class Simples {
    public static void main(String[] args) {

        String nome = "Marcos";
        String sobrenome = "Augusto";

        System.out.println(String.format("%2$s %1$s", nome, sobrenome));
/*
        String nome = "Marcos Augusto da Silva Vieira Franco Santos Aparecido";
        Integer matricula = 158;
        Double salario = 22248.52;
        LocalDate dataAdm = LocalDate.now();

        //faz com que tenha obrigatoriamente 5 digitos %05d
        //Quantidade minima e máxima de caracteres para padronização de campo %30s(Esquerda) %-30s(Direita)

        String textoImpresso = String.format("Mat.: %05d  - Nome: %-15.15s -  Sal.: %,.2f - Data: %td/%<tm/%<tY" ,
                matricula, nome, salario, dataAdm);

 */

        //s(String), d(Inteiro), f(Valores int e etc), t(Time e Date)

        //System.out.println(textoImpresso);


       /* Verbosidade e Risco
        String nome = "Marcos ";
        String sobrenome = "Augusto";
        String textoImpresso = "Olá ".concat(nome).concat(sobrenome);

        System.out.println(textoImpresso);
        */
    }

}
