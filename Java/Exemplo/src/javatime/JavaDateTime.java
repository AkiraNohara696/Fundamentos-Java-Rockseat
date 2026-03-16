package javatime;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class JavaDateTime {

    public static void main(String[] args) {

        LocalDate localDate = LocalDate.now();
        LocalTime localTime = LocalTime.of(19,17,21);
        esperaDataHora(localDate.atTime(localTime));

    }

    static void esperaDataHora(LocalDateTime data){
    }

/*
        LocalDateTime dataHora =  LocalDateTime.of(2023,10,01,13,14,5);
        esperaData(dataHora.toLocalDate());
        esperaHora(dataHora.toLocalTime());
    }

    static void esperaData(LocalDate data){

    }

    static void esperaHora(LocalTime hora){

    }

    /*
    extração parcial de recursos
 */

}
