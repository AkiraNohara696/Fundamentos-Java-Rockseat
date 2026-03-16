package lacos_repeticao;

public class For {
    public static void main(String[] args) {

        //Exemplo de execução de código
       /* for(int i = 0; i <= 20; i++){
            System.out.println(i + " - Carneirinho");
        }

        */

        /*int i

        for(; int i <= 20; ){
            System.out.println(i + " - Carneirinho");
            i = i + 2;
        }

         */

        String alunos [] = {"FELIPE", "JONAS", "RAYSSA", "MARCOS"};

        for(int x = 0; x <= alunos.length; x++){
            System.out.println("Aluno no indice x= " + x + " é " + alunos[x]);
        }

        //Faz a variavel temp, fazer a lista de todos os valores
        for(String aluno : alunos){
            System.out.println(aluno);
        }

    }
}
