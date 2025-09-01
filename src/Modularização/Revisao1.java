package Modularização;

import java.util.Scanner;

public class Revisao1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;

        for (int i = 0; i <= 10; i++) {
            System.out.println("digite seu salario: ");
            int salario = sc.nextInt();
            total = total + salario;
        }

        System.out.println("o total de salario é de: " + total);

    }
}
