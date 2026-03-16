package pilares_poo;

public abstract class SistemaMensagemInstanea {

    public abstract void enviarMensagem();
    public abstract void receberMensagem();


    private boolean validarConectadoInternet(){
        System.out.println("Validando se tem conexão");
        return true;
    }

    private void salvandoMensagem(){
        System.out.println("Salvando historico mensagem");

    }

}
