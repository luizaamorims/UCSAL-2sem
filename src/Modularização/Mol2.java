package Modularização;

import java.util.Scanner;

public class Mol2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = sc.nextInt();
        voto(idade);

    }

    public static void voto(int idade) {
        if (idade <= 15) {
            System.out.println("Sem permicao para votar");
        }
        if (idade >= 16 && idade <= 17 || idade > 65) {
            System.out.println("Voto facultativo");

        } else {
            System.out.println("Voto obrigatório");
        }

    }
}
