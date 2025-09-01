package Modularização;

import java.util.Scanner;

public class Mol1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("quantos alunos?");
        int quant = sc.nextInt();

        Calculaaluno(quant, sc);

        sc.close();

    }

    public static void Calculaaluno(int quant, Scanner sc) {

        int media = 0;

        for (int i = 0; i < quant; i++) {
            System.out.println("digite o nome do aluno: ");
            String nome = sc.next();
            System.out.println("digite a nota 1 do aluno: ");
            int nota1 = sc.nextInt();
            System.out.println("digite a nota 2 do aluno: ");
            int nota2 = sc.nextInt();
            System.out.println("digite a nota 3 do aluno: ");
            int nota3 = sc.nextInt();
            System.out.println("digite a nota 4 do aluno: ");
            int nota4 = sc.nextInt();

            media = (nota1 + nota2 + nota3 + nota4) / 4;

            if (media >= 7) {
                System.out.println(nome + ", Aluno aprovado");
            }
            if (media >= 5 && media < 7) {
                System.out.println(nome + ", prova final");
            } else {
                System.out.println(nome + ", Aluno em recuperação");
            }
        }
    }
}
