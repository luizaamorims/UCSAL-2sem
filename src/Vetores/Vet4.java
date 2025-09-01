package Vetores;

import java.util.Scanner;

public class Vet4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet = new int[100];
        int cont = 0;

        System.out.println("Digite as medias dos alunos e 999 para sair");

        for (int i = 0; i < vet.length; i++) {
            int input = sc.nextInt();
            if (input != 999) {
                vet[i] = input;
                cont++;
            } else {
                break;
            }
        }

        int resposta = calculaMedia(vet, cont);
        System.out.println("a media da turma e " + resposta);

    }

    public static int calculaMedia(int[] vet, int cont) {

        int total = 0;

        for (int i = 0; i < cont; i++) {
            total = total + vet[i];
        }

        int media = (total / cont);
        return media;
    }
}
