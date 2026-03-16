package poo;

public class Cliente {

    String nome;
    Double limiteCredito = 10.0;

    public void solicitarLimiteCredito(double valorSolicitado){
        limiteCredito =  valorSolicitado;
    }

    public void comprar(Double valorProduto){
        limiteCredito = limiteCredito - valorProduto;
    }
    /*Contrutor é identico ao nome da classe*/

    //sombreamento de atributo, é quando usamos o mesmo nome de variavel
    //e para distinguir usamos o this da o mesmo resultado, mas com informações que são obrigados a existir
    public Cliente(String nome){
        this.nome = nome;
    }


}
