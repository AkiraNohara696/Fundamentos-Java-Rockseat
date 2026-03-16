package poo;

public class Sistema {

    public static void main(String[] args) {

        Cliente gleyson = new Cliente("Gleyson sampaio");
        System.out.println(gleyson.limiteCredito);
        gleyson.solicitarLimiteCredito(300.0);
        System.out.println(gleyson.limiteCredito);

        gleyson.comprar(50.0);

        Cliente rayssa = new Cliente("Rayssa Alves Dias");
        System.out.println(rayssa.limiteCredito);
        rayssa.solicitarLimiteCredito(200.0);
        System.out.println(rayssa.limiteCredito);

        System.out.println("Limite do(a) " + rayssa.nome + " " + rayssa.limiteCredito);
        System.out.println("Limite do(a) " + gleyson.nome + " " + gleyson.limiteCredito);

    }
}
