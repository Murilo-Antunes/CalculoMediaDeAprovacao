import model.Aluno;

public class MediaDeAprovacaoApp {
    public static void main(String[] args) {
        System.out.println("** CÁLCULO DE MÉDIA ESCOLAR **");
        System.out.println("-----------------------------------------------------------");

        Aluno MediaDeAprovacao = new Aluno();

        MediaDeAprovacao.solicitarDados();
    }
}
