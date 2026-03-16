package condição_ternária;

public class Switch {

    public static void main(String[] args) {

        String sigla = "M";

        switch (sigla){
            case "M":{
                System.out.println("Manhã");
                break;
            }
            case "T":{
                System.out.println("Tarde");
                break;
            }
            case "N":{
                System.out.println("Noite");
                break;
            }
        }

    }
}
