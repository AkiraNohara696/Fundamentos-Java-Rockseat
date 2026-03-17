package sistema.usuario;

import java.util.ArrayList;
import java.util.List;

public class AddUsuario {

    List<DadosUsuario> dados = new ArrayList<>();

    public AddUsuario(){
        dados.add(new DadosUsuario("Marcos", 1, 11987654321L));
        dados.add(new DadosUsuario("Ana", 2, 11976543210L));
        dados.add(new DadosUsuario("Carlos", 3, 11965432109L));
        dados.add(new DadosUsuario("Fernanda", 4, 11954321098L));
        dados.add(new DadosUsuario("Juliana", 5, 11943210987L));
    }


}
