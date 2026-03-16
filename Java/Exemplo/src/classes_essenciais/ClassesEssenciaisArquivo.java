package classes_essenciais;

import java.util.Scanner;

public class ClassesEssenciaisArquivo {
    public static void main(String[] args) {

        String nome = null;
        Integer idade = null;
        Double peso = null;

        String stringLinhaArquivo = "glayson sampaio;32;58.75"; // conjunto de informações
        Scanner sc = new Scanner(stringLinhaArquivo);
        sc.useDelimiter(";");//definindo um delimitador
        //conhecendo novos recursos

        int index = 0;
        while(sc.hasNext()){ //Olha um conceito de controle de repetição sendo aplicado
            if (index == 0)
                nome = sc.next();
            else if (index == 1)
                idade = Integer.valueOf(sc.next());
            else
                peso = Double.valueOf(sc.next());

            index++;
        }

        System.out.println("Seu nome é: " + nome);
        System.out.println("Sua idade é: " + idade);
        System.out.println("Seu peso é: " + peso);



    }

}
