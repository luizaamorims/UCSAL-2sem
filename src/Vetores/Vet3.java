package Vetores;

import java.util.Scanner;

public class Vet3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] vet = {2, 5, 6, 2, 8, 2, 9};
        int cont = 0;

        System.out.println("digite um numero: ");
        int n = sc.nextInt();

        for (int i=0; i<vet.length; i++) {
            if (vet[i] == n) {
                cont++;

            }
        }

        System.out.println("o numero digitado aparece " + cont + " vezes no vetor");

    }
}
