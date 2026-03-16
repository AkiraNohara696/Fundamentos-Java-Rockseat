package nio;

import java.io.File;
import java.io.IOException;

public class JavaFileIO {
    public static void main(String[] args) {

        /*Sempre temos que verificar previamente os diretorios que iremos atuar*/
        File diretorio = new File("C:\\Rocket_Test\\Aula-java");
        System.out.println("diretorio existe?" + diretorio.exists());
        if (!diretorio.exists()) {
            //Mkdir cria um diretorio e o Mkdirs cria o diretorio e os sub diretorios
            diretorio.mkdirs();//Criação de diretorio(pasta)
            System.out.println("Diretorio criado");
        }
        try {
            File arquivo = new File(diretorio, "Teste_criacao.csv");
            System.out.println(arquivo.exists());

            arquivo.createNewFile();
            System.out.println(arquivo.exists());

        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
