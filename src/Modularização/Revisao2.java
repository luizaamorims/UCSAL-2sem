package Modularização;

import java.util.Scanner;

public class Revisao2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double porcent;

        System.out.print("Digite seu saldo medio: ");
        double saldo = sc.nextDouble();

        if (saldo <= 200) {
            System.out.println("nenhum credito!");
        }
        else if (saldo > 200 && saldo <= 400) {
            porcent = (20 * saldo) / 100;
            System.out.println("20% de credito: " + porcent);
        }
        else if (saldo > 400 && saldo <= 600) {
            porcent = (30 * saldo) / 100;
            System.out.println("30% de credito: " + porcent);
        }
        else if (saldo > 600) {
            porcent = (40 * saldo) / 100;
            System.out.println("40% de credito: " + porcent);
        }
        else {
            System.out.println("Valor invalido!");
        }
    }
}
