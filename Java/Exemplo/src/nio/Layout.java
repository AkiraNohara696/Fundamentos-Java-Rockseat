package nio;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.DecimalFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Layout {
    public static void main(String[] args) {

        List<Cadastro> cadastros =  new ArrayList<>();

        cadastros.add(new Cadastro("Marcos Augusto", "M", 45123697898L, LocalDate.of(2006,11,04), 36.0, true ));
        cadastros.add(new Cadastro("Rayssa Alves", "F", 45123869729L, LocalDate.of(2005,11,04), 36.0, true ));
        cadastros.add(new Cadastro("Deyse Vieira", "F", 45121497258L, LocalDate.of(1986,11,04), 36.0, true ));
        cadastros.add(new Cadastro("Valdirene Sonia Silva", "F", 45189697598L, LocalDate.of(1996,11,04), 36.0, true ));

        //escreverLayoutDelimitado(cadastros);

        //lerLayoutDelimitado();

        //escreverLayoutPosicional(cadastros);

        List<Cadastro> cadastrosObtidos = lerLayoutPosicional();
        cadastrosObtidos.forEach(c -> System.out.println(c));
    }

    public static void escreverLayoutDelimitado(List<Cadastro> cadastros){
            try {
                StringBuilder conteudo = new StringBuilder();

                for (Cadastro cadasto : cadastros){
                    conteudo.append(cadasto.getNome() + ";");
                    conteudo.append(cadasto.getSexo() + ";");
                    conteudo.append(cadasto.getTelefone() + ";");
                    conteudo.append(cadasto.getDataNascimento() + ";");
                    conteudo.append(cadasto.getValorSugerido() + ";");
                    conteudo.append(cadasto.isCliente());
                    conteudo.append(System.lineSeparator());

                }


                Path arquivoDestino = Paths.get("C:\\Rocket_Test\\Teste_criacao.csv");
                Files.write(arquivoDestino, conteudo.toString().getBytes(StandardCharsets.UTF_8));

            }catch (Exception e){
                e.printStackTrace();
            }
    }

    public  static List<Cadastro> lerLayoutDelimitado() {
        List<Cadastro> cadastros = new ArrayList<>();
        try{
            Path origem = Paths.get("C:\\Rocket_Test\\Teste_criacao.csv");

            //imprimindo cada linha do arquivo
            List<String> linhas = Files.readAllLines(origem);
            for (String linha:linhas){
                String[] colunas = linha.split(";"); //-> Quebra uma linha em coluna
                String nome = colunas[0];
                String sexo = colunas[1];
                Long telefone = Long.valueOf(colunas[2]);
                LocalDate dataAniversario = LocalDate.parse(colunas[3]);
                Double valorSugerido = Double.valueOf(colunas[4]);
                boolean cliente =  Boolean.valueOf(colunas[5]);

                //Criando um novo cadastro e adcionando na lista de acordo com os valore de cada coluna
                cadastros.add(new Cadastro(nome,sexo,telefone,dataAniversario,valorSugerido,cliente));

            }

        }catch(Exception e){
            e.printStackTrace();
        }
        return cadastros;
    }

    public static void escreverLayoutPosicional(List<Cadastro> cadastros){

        try {

            StringBuilder conteudo = new StringBuilder();
            for (Cadastro cadastro:cadastros){
                String nome = cadastro.getNome();
                if (nome.length() > 30)
                    nome = nome.substring(0,30);
                if (nome.length() < 30)
                    nome = String.format("%-30s", nome);

                conteudo.append(nome);
                conteudo.append(cadastro.getSexo().toUpperCase());
                conteudo.append(cadastro.getTelefone());
                conteudo.append(cadastro.getDataNascimento());

                DecimalFormat decimalFormat = new DecimalFormat("#0000.00");

                String valorFormatado = decimalFormat.format(cadastro.getValorSugerido());
                conteudo.append(valorFormatado.replaceAll(",", ".")); // -> troca , por .
                conteudo.append(cadastro.isCliente() ? "1" : "0");

                //nova linha
                conteudo.append(System.lineSeparator());
            }

            System.out.println(conteudo.toString());

            Path arquivo = Paths.get("C:\\Rocket_Test\\Teste_criacao.txt");

            Files.write(arquivo, conteudo.toString().getBytes(StandardCharsets.UTF_8));


        }catch (Exception e){
            e.printStackTrace();
        }
    }


    public  static List<Cadastro> lerLayoutPosicional(){
        List<Cadastro> cadastros = new ArrayList<>();

        try {
            Path origem = Paths.get("C:\\Rocket_Test\\Teste_criacao.txt");

            List<String> linhas = Files.readAllLines(origem);

            for (String linha:linhas){
                String nome = linha.substring(0,30).trim(); //-> Pego os caracteredas da direita para a esquerda
                String sexo = linha.substring(30,31);
                Long telefone = Long.valueOf(linha.substring(31,42));
                LocalDate dataAniversario =  LocalDate.parse(linha.substring(42,52));
                Double valorSugerido = Double.valueOf(linha.substring(52,59));
                boolean cliente = Boolean.valueOf(linha.substring(59,60).equals("1"));

                cadastros.add(new Cadastro(nome, sexo, telefone, dataAniversario, valorSugerido, cliente));
            }

        }catch (Exception e){
            e.printStackTrace();
        }

        return cadastros;
    }


}
