/*Identificação de onde está o nosso principal*/

package br.com.softhouse;

/*Para importar classes, é necessário entender como funciona*/

import java.math.BigDecimal;

/*nome qualificado é a descrição precisa de onde vem e tem como trazer outra com o mesmo para ca*/
import br.com.softhouse.model.User;

public class MinhaClasse {
    public static void main(String[] args) {

        /*Todas as classes do java.lang não precisa ser importada
         * apenas as que seja diferentes disso*/

        String nome =  "Glayson";
        Integer idade = null;
        BigDecimal altura = BigDecimal.ONE;

        System.out.println(altura);

       br.com.softhouse.model.User user = new br.com.softhouse.model.User();

       User userLocal = new User();




    }


}
