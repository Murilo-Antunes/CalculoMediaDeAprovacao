package model;

import java.util.Scanner;

public class Aluno {
    double nota1;
    double nota2;
    double nota3;
    double nota4;
    String nomeDoAluno;
    double mediaFinal;

    public void solicitarDados(){
        Scanner leitor = new Scanner(System.in);

        System.out.print("Por favor, digite o nome do(a) aluno(a): ");
        nomeDoAluno = leitor.nextLine();

        System.out.print("Digite a primeira nota: ");
        nota1 = leitor.nextDouble();

        System.out.print("digite a segunda nota: ");
        nota2 = leitor.nextDouble();

        System.out.print("digite a terceira nota: ");
        nota3 = leitor.nextDouble();

        System.out.print("digite a quarta nota: ");
        nota4 = leitor.nextDouble();

        System.out.println("-----------------------------------------------------------");

        calcularMedia();
    }

    public void calcularMedia(){
        mediaFinal = (nota1 + nota2 + nota3 + nota4) / 4 ;

        mostrarResultados();
    }

    public void mostrarResultados(){
        String mediaFinalDuasCasas = String.format("%.2f", mediaFinal);

        System.out.println("Média do(a) aluno(a) " + nomeDoAluno + ": " + mediaFinalDuasCasas);

        if (mediaFinal >= 5){
            System.out.println("Resultado: O(A) aluno(a) " + nomeDoAluno + " está aprovado(a)!");
        } else if(mediaFinal < 4){
            System.out.println("Resultado: O(A) aluno(a) " + nomeDoAluno + " está reprovado(a)!");
        } else{
            System.out.println("Resultado: O(A) aluno(a) " + nomeDoAluno + " está em recuperação!");
        }
    }
}
