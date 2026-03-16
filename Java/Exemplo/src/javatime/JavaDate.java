package javatime;

public class JavaDate {
    public static void main(String[] args) {

        //LocalDate dataAtual = LocalDate.now(); //puxa a data diretamente pelo nosso SO

        //LocalDate meuAniversario = LocalDate.of(2006,11,04);
        //com metodo of podemos definir uma data que seja pré-definida

        /*Forma de definição
        * LocalDate dataPadrão = LocalDate.of(2006.Month.january,04)
        *
        * */

        //String data = "2023-01-17";
        //Conversão de String para LocalDate
        //LocalDate meuAniversario = LocalDate.parse(data);


        /*
        String data = "17/01/2023";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate meuAniversario = LocalDate.parse(data, formatter);

         Conforme necessário quando não estiver em yyyy-MM-dd, temos que formatar ao correto
         */

/*
        LocalDate niver = LocalDate.of(2023,11,26);
        LocalDate meuAniversario = niver.plusYears(15);
        Valida o aumento de Anos para saber que ano será daqui 15 anos

*/
/*
        LocalDate niver = LocalDate.of(2023,11,26);
        LocalDate meuAniversario = niver.minusYears(52);
        Valida a redução de Anos para saber que ano foi a 52 anos
*/
/*
        LocalDate data1 = LocalDate.of(2023,12,26);
        LocalDate data2 = LocalDate.of(2023,11,26);
        //Validação se a data1 depois, antes ou igual a data2
        System.out.println(data1.isAfter(data2));
        System.out.println(data1.isBefore(data2));
        System.out.println(data1.isEqual(data2));
*/

        /*
        LocalDate data = LocalDate.of(2023,12,26);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        System.out.println(data);
        System.out.println(formatter.format(data));

        Formatação de data para apresentar ao usúario

*/
/*
        LocalDate data =  LocalDate.of(2026,11,13);

        String dataFormata = data.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG));
        System.out.println(dataFormata);
        dataFormata = data.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM));
        System.out.println(dataFormata);
        dataFormata = data.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT));
        System.out.println(dataFormata);
        dataFormata = data.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL));
        System.out.println(dataFormata);

        Tipos de apresentação da data, se será mais completa, menos, com detalhes ou sem

 */
/*
        LocalDate data = LocalDate.of(2026,3,9);
        Locale[] locales= {Locale.CANADA, Locale.CHINA, Locale.UK, new Locale("pt","BR"), Locale.US};

        for (Locale locale:locales){
            String dataFormata = data.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.SHORT).withLocale(locale));
            System.out.println(dataFormata);
        }
        Formatação de data em diversos paisés para apresentação

*/
/*
        LocalDate data = LocalDate.of(2021, 8, 23);

        System.out.println(data.getDayOfMonth()); -> Retorba o dia do mês
        System.out.println(data.getYear()); -> Retorna o ano
        System.out.println(data.getMonth()); -> Retorna o elemento do enum em java.time
        System.out.println(data.getMonthValue()); -> Retorna o número do mês entre 1-12

*/

    }
}
