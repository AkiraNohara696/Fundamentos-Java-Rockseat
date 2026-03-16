package try_cath;

import java.util.InputMismatchException;
import java.util.Locale;
import java.util.Scanner;

public class AboutMe {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Digite seu nome");
        String nome = sc.next();

        System.out.println("Digite seu Sobrenome");
        String sobrenome = sc.next();

        System.out.println("Digite sua idade");
        int idade = sc.nextInt();

        System.out.println("Sua altura");
        double altura = 0;

        try{
            altura = sc.nextDouble();

        }catch(InputMismatchException e) {
        System.err.println("Altura inválida");
        }catch (NumberFormatException e){
            System.err.println("Número inválido");
        }

        System.out.println("Me chamo " + nome + " " + sobrenome);
        System.out.println("Tenhos " + idade + " anos e " + altura + " de altura");
    }
}
