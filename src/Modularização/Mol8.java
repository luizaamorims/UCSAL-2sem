package Modularização;

import java.util.Scanner;

public class Mol8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet1 = new int[10];
        int[] vet2 = new int[10];

        System.out.println("digite os numeros do primeiro vetor: ");

        for (int i = 0; i < vet1.length; i++) {
            vet1[i] = sc.nextInt();
        }

        System.out.println("digite os numeros do segundo vetor: ");
        for (int i = 0; i < vet2.length; i++) {
            vet2[i] = sc.nextInt();
        }

        vetor3(vet1, vet2);

    }

    public static void vetor3(int[] vet1, int[] vet2) {
        int[] vet3 = new int[10];

        for (int i = 0; i < vet3.length; i++) {
            vet3[i] = vet1[i] + vet2[i];
        }

        System.out.println("vetor gerado: ");
        for (int i = 0; i < vet3.length; i++) {
            System.out.println(vet3[i]);
        }
    }
}
