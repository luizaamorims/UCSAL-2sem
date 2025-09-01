package Vetores;

import java.util.Scanner;

public class Vet1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int cont = 0;
        int[] vet = new int[20];

        System.out.println("Digite um vetor e 999 para sair");

        for (int i = 0; i < vet.length; i++) {
            int input = sc.nextInt();
            if (input != 999) {
                vet[i] = input;
                cont++;
            } else {
                break;
            }
        }

        int resposta;
        resposta = lervet(vet, cont);
        System.out.println("o indice de maior valor e " + resposta);

    }

    private static int lervet(int[] vet, int cont) {

        int maior = vet[0];
        int posicaomaior = 0;

        for (int i = 0; i < cont; i++) {
            if (vet[i] > maior) {
                maior = vet[i];
                posicaomaior = i;

            }
        }
        return posicaomaior;
    }
}
