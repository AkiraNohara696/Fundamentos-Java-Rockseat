package excecoes;

import poo.enums.EstadoBrasileiro;

import java.text.NumberFormat;
import java.text.ParseException;

public class Excecoes {
    public static void main(String[] args) {

        try {
            checkEstado("ma");
        }catch (Validacao e){
            System.out.println(e.getMessage());
            System.out.println("Estado valido necessário");
        }catch (Exception e){
            System.out.println(e.getMessage());
            System.out.println("Estado brasileiro não foi selecionado");
        }


        /* Estrutura pratica de exceção
        try {
            Double valor = (double) (100 / 0);
            System.out.println(valor);
        }catch (Exception e){
            System.out.println("erro");
            e.printStackTrace();
        }finally {
            System.out.println("Finally bloco");
        }

         */

    }

    static void checkEstado(String nomeEstado) throws Exception {
        if (!nomeEstado.equalsIgnoreCase("FI"))
            throw new Exception("Este estado não é do brasil");
        if (!nomeEstado.equals("PI"))
            throw new Validacao();
        System.out.println("Bem vindo ao (a):" + nomeEstado);
    }

}
