package Vetores;

import java.util.Scanner;

public class Vet2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet = new int[50];

        System.out.println("digite um vetor de 50 posicoes");

        for (int i= 0; i<vet.length; i++) {
            vet[i] = sc.nextInt();
        }

        System.out.println("vetor invertido: ");

        for (int i = vet.length - 1; i>= 0; i--) {
            System.out.println(vet[i]);
        }

    }
}
