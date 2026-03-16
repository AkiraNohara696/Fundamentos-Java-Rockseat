package classes_essenciais;

import java.sql.SQLOutput;
import java.util.Scanner;

public class ClassesEssenciais {
    public static void main(String[] args) {

        /*Mensagem  de texto que informa informações ou qualquer coisa ao usuario*/

        System.out.println("Gleyson");
        System.out.println("Sampaio");

        //Mensagem informativa de erro

        System.err.println("Erro");

        //Esquema de fluxo de tentativa e informação de erro
        try{
            System.out.println("Dividindo por 0");
            System.out.println(1/0);
        }catch (Exception ex){
            System.err.println("Divisão por 0 ");
        }

        //System.in ajuda a questão de receber dados mesmo sem interface

        Scanner sc = new Scanner(System.in);
        System.out.println("Diga seu nome: ");
        String nome = sc.next();

        System.out.println("Diga sua idade: ");
        String idade = sc.next();

        System.out.println("Seu nome é : " + nome);
        System.out.println("Seu nome é : " + idade);

    }
}
