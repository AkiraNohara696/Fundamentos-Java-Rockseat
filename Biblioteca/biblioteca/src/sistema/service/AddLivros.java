package sistema.livros_sistema;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AddLivros {

    List<InfoLivros> info = new ArrayList<>();

    public AddLivros(){
        info.add(new InfoLivros("Clean Code", "Robert C. Martin", "Prentice Hall",LocalDate.of(2008,8,1), 1, 1));
        info.add(new InfoLivros("Effective Java", "Joshua Bloch", "Addison-Wesley", LocalDate.of(2018,1,6), 3, 2));
        info.add(new InfoLivros("Head First Java", "Kathy Sierra", "OReilly", LocalDate.of(2005,2,9), 2, 3));
        info.add(new InfoLivros("Design Patterns", "Erich Gamma", "Addison-Wesley", LocalDate.of(1994,10,31), 1, 4));
        info.add(new InfoLivros("Refactoring", "Martin Fowler", "Addison-Wesley", LocalDate.of(2018,11,19), 2, 5));
    }

    public void Apresentacao(){
        for (InfoLivros livros:info){
            System.out.println(livros.titulo + " - " + livros.autor + " - " + livros.edicao);
        }
    }


}
