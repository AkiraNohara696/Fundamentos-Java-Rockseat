package javabeans;

public class Aluno {

    private String nome;
    private int idade;

    public String getNome() {
        return nome;
    }
    public void setNome(String newNome) {
        nome = newNome;
    }
    public int getIdade() {
        return idade;
    }
    public void setIdade(int newIdade) {
        if(newIdade < 0 || newIdade > 150)
            throw new IllegalArgumentException("A idade deve ser maior que zero ou ser menor que 150");
        this.idade = newIdade;
    }
}
