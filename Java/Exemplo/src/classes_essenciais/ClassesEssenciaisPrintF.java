package classes_essenciais;

public class ClassesEssenciaisPrintF {
    public static void main(String[] args) {

        String nome = "Gleyson";
        int idade = 32;
        double peso = 1.58;
        double renda = 3234.56;

        System.out.printf("Nome: %s idade: %d Peso: %.2f Renda: R$ %,.3f", nome, idade, peso, renda);
    }
}
