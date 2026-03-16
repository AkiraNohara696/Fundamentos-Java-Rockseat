package lacos_repeticao;

import java.util.concurrent.ThreadLocalRandom;

public class ExemploWhile {
    public static void main(String[] args) {

        double mesada = 50.0;//valor para validação
        while (mesada > 0){//executa enquanto a mesada for acima de 0
            Double valorDoce = valorAleatrorio(); //Metodo que gera o número aleatrorio foi chamado

            if(valorDoce > mesada)//se o valor do doce for maior que a mesada
                valorDoce = mesada; //coloca o valor do doce igual a mesada

            //printf é um outro jeito de impressão dos valroes que auxilia dependendo do contexto
            System.out.printf("Doce no valor: %.2f  Adcionado ao carrinho \n", valorDoce);
            mesada -= valorDoce; //Retira o valor do doce da mesada
        }


    }


    //Usada para realizar a geração de números aleatorios em um metodo
    private static double valorAleatrorio(){
        return ThreadLocalRandom.current().nextDouble(6,15);
    }
}
