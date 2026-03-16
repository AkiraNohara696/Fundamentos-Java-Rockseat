package comparacao;


public class ComparacaoApp {
    public static void main(String[] args) {

        Carro carro1 = new Carro("Branca", "Fiat", "Paliio");
        Carro carro2 = new Carro("Branca", "Fiat", "Chevete");
        Carro carro3 = new Carro("Branca", "Fiat", "Paliio");
        Carro carro4 = new Carro("Branca", "Fiat", "Paliio");
        Carro carro5 = new Carro("Branca", "Fiat", "Paliio");
        Carro carro6 = new Carro("Branca", "Fiat", "Paliio");

        Carro carro7 = carro1;

        System.out.println(carro7 == carro1);

        System.out.println(carro1.equals(carro2));
        System.out.println(carro1.equals(carro3));


    }



}


