package javatime;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class JavaTime {
    public static void main(String[] args) {
/*
        LocalTime hora = LocalTime.now();

        LocalTime horaEspecifica = LocalTime.of(12,28,5);

        LocalTime horaDeString = LocalTime.parse("12:52");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HHmmss");
        LocalTime horaDespradonizada = LocalTime.parse("132142",formatter);

        System.out.println(hora);
        System.out.println(horaEspecifica);
        System.out.println(horaDeString);
        System.out.println(horaDespradonizada);

Formatação e como entrar em hora correta

*/
/*
        LocalTime hora = LocalTime.now();
        LocalTime horaMais = hora.plusHours(2);
        LocalTime horaMenos = hora.minusHours(1);

        System.out.println(horaMais);
        System.out.println(horaMenos);
        System.out.println(hora);

    Aumento e redução de horas

*/
/*
        LocalTime hora = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:ss:mm");
        String horaformata = hora.format(formatter);
        System.out.println(hora);
        System.out.println(horaformata);

    Formato de hora

*/


    }
}
