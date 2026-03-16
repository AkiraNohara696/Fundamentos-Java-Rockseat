package condição_ternária;

public class Exercicio {
    public static void main(String[] args) {

        String sigla = "T";

        switch (sigla) {
            case "B":{
                System.out.println("BASIC: 100 Minutos de Ligação");
                break;
            }
            case "M":{
                System.out.println("BASIC: 100 Minutos de Ligação + WhatsApp e Instagram grátis");
                break;
            }
            case "T":{
                System.out.println("BASIC: 100 Minutos de Ligação + WhatsApp e Instagram grátis + 5 GB Youtube");
                break;
            }
        }

    }
}
