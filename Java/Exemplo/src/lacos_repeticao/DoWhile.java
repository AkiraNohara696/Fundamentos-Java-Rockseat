package lacos_repeticao;

import java.util.Random;

public class DoWhile {

    private static int numeroTentativas = 0;

    public static void main(String[] args) {
        System.out.println("Discando...");

        //bloco de código que indica se o telefone ainda está tocando e quando
        //chamada cai
        do {
            System.out.println("Telefone Tocando...");
        }while (tocando());
        //valida se vai retornar atendida ou não atendida
        if (numeroTentativas < 5)
            System.out.println("Alô");
        else
            System.out.println("Não atendeu");
    }

    //Faz a simulação de toque do celular
    private static boolean tocando(){
        //acumula tentativa para validar se terá chegado no tempo máximo
        numeroTentativas++;
        //geração de um número aleatorio para saber se vai ringar até atender ou desligar
        boolean atendeu = new Random().nextInt(10) == 1;
        //valida se atendeu ou se não atendeu
        if (numeroTentativas >= 5)
            return false;
        else
            return !atendeu;
    }
}
