package break_continue;

public class Break {
    public static void main(String[] args) {

        //Por conta do break o laço teve uma nova condição que o tornou false antes do previsto
        for(int numero = 1; numero <= 5; numero++){
            if(numero == 3)
                break;
            System.out.println(numero);

        }

        //ele continua se tiver o número 3, mas como ele entra como fator booleano, acaba não sendo gerado
        for(int numero = 1; numero <= 5; numero++){
            if(numero == 3)
                continue;
            System.out.println(numero);
        }
    }
}
