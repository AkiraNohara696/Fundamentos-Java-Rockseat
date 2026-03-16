package classes_essenciais;

public class ClassesEssenciaisString {

    public static void main(String[] args) {
        String nome = "Gleyson";
        nome = nome.concat(" Sampaio");
        nome = nome.concat(" Sou desenvolvedor");

        System.out.println(nome);


        //StringBuilder serve para um conjunto de concatenações de Strings

        StringBuilder sb =  new StringBuilder();
        sb.append("Gleyson ");
        sb.append("Sampaio ");

        System.out.println(sb);

    }
}
