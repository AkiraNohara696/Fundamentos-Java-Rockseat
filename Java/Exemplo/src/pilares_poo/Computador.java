package pilares_poo;

public class Computador {

    public static void main(String[] args) {

    SistemaMensagemInstanea smi = null;
    String Escolha = "msm";

    if (Escolha == "tlg")
        smi = new TelegramMensseger();
    else if (Escolha == "msm")
        smi = new MSMensseger();
    else if (Escolha == "fcb")
        smi = new FacebookMensseger();

    smi.enviarMensagem();
    smi.receberMensagem();


    }
}
