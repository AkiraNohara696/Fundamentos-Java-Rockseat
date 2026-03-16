package nio;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class LeituraEscrita {
    public static void main(String[] args) {
        try {
           /*Caminho dos arquivos*/
            Path path = Paths.get("C:\\Rocket_Test\\Aula-java\\Teste_criacao.txt");


            //Com a lista temos mais liberdade para conseguir manipular os dados
            List<String> linhas = Files.readAllLines(path);
            linhas.forEach(l -> System.out.println(l));

            List<String> nomes = new ArrayList<>();
            nomes.add("Marcos");
            nomes.add("Rayssa");

            StringBuilder conteudo =  new StringBuilder();
            nomes.forEach(n-> conteudo.append(n + "\n"));

            Files.write(path, conteudo.toString().getBytes(StandardCharsets.UTF_8));

            /*Forma de inserção de dados em arquivos
            String conteudo = "Gleyson Sampaio";
            Files.write(path, conteudo.getBytes(StandardCharsets.UTF_8));
                */
            //Metódo mais sofisticado
            //String conteudo = Files.readString(path);
            //System.out.println(conteudo);


            /*
            //Leitura do arquivoas e conversão de todos os caracteres
            //de uma só vez
            byte[] bytesarquivos = Files.readAllBytes(path);

            //Transformar os bytes em uma String
            String conteudo = new String(bytesarquivos);
*/

        }catch (Exception ex){
            ex.printStackTrace();
        }
    }
}
