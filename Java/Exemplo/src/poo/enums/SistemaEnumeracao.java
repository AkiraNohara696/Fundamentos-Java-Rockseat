package poo.enums;

public class SistemaEnumeracao {

    public static void main(String[] args) {

        for (EstadoBrasileiro eb: EstadoBrasileiro.values()){
            System.out.println(eb);
        }

       /* EstadoBrasileiro eb = EstadoBrasileiro.valueOf("SAO_PAULO");

        System.out.println(eb.getNome() + " " + eb.getSigla());*/

    }

}
