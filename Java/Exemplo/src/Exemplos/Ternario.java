package Exemplos;

public class Ternario {
    public static void main(String[] args) {

        String nome = "Iza";
        int idade = 19;
        final int MAIOR_IDADE = 18;
        boolean maiorIdade = idade >= MAIOR_IDADE;

//Se a expressão for verdadeira imprime o primeiro texto depois de ? e caso seja falso o
//depois de :
        String mensagem = nome + " é " + (maiorIdade ? " é de maior" : "não é de maior");

        System.out.println(mensagem);

    }
}
