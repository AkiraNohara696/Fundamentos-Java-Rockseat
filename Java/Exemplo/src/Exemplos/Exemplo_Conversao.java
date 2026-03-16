package Exemplos;

public class Exemplo_Conversao {

    public static void main(String[] args) {

        //explicita

        double d = 156.66;
        int i = (int) d;
        System.out.println(i); //Converte apresentando o primeiro valor

        //implicita

        //double e = 156.66;
        //int c = e;
        //System.out.println(e); //Não converte

        //Recurso Wraper

        Double f = 156.66;
        Integer v = f.intValue();
        System.out.println(v); //imprimiu perfeitamente, resultado igual ao Explicito

    }


}
