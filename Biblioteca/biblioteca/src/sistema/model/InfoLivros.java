package sistema.livros_sistema;

import java.time.LocalDate;

public class InfoLivros {

        public String titulo;
        public String autor;
        public String editora;
        public LocalDate dataPublicacao;
        public Integer edicao;
        public Integer id;

    public InfoLivros(String titulo, String autor, String editora, LocalDate dataPublicacao, Integer edicao, Integer id) {
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.dataPublicacao = dataPublicacao;
        this.edicao = edicao;
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getEditora() {
        return editora;
    }

    public LocalDate getDataPublicacao() {
        return dataPublicacao;
    }

    public Integer getEdicao() {
        return edicao;
    }

    public Integer getId() {
        return id;
    }

    @Override
    public String toString() {
        return "InfoLivros{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", editora='" + editora + '\'' +
                ", dataPublicacao=" + dataPublicacao +
                ", edicao=" + edicao +
                ", id=" + id +
                '}';
    }
}
