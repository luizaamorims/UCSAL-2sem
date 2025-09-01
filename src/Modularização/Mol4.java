package Modularização;

import java.util.Scanner;

public class Mol4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = sc.nextInt();
        Categoria(idade);

    }

    public static void Categoria(int idade) {
        if (idade >= 5 && idade <= 7) {
            System.out.println("Infantil A");
        }
        if (idade >= 8 && idade <= 10) {
            System.out.println("Infantil B");
        }
        if (idade >= 11 && idade <= 13) {
            System.out.println("Juvenil A");
        }
        if (idade >= 14 && idade <= 17) {
            System.out.println("juvenil B");
        }
        if (idade > 18) {
            System.out.println("Senior");
        }
    }
}
