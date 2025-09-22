import model.MediaDeAprovacao;

public class MediaDeAprovacaoApp {
    public static void main(String[] args) {
        System.out.println("** CÁLCULO DE MÉDIA ESCOLAR **");
        System.out.println("-----------------------------------------------------------");

        MediaDeAprovacao MediaDeAprovacao = new MediaDeAprovacao();

        MediaDeAprovacao.solicitarDados();
    }
}
