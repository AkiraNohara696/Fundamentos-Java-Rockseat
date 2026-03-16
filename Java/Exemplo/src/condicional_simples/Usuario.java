package condicional_simples;

public class Usuario {

    public static void main(String[] args) {
        double saldo = 18.0;
        double valorSolicitado = 17.0;

        if(valorSolicitado < saldo) {
            saldo = saldo - valorSolicitado;
            System.out.println("Saque Relizado com sucesso");
        }else{
            System.out.println("Saldo insuficiente");
        }


        }

}
