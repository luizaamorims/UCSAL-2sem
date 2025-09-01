package Modularização;

import java.util.Scanner;

public class Mol7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int operacao = 0;

        System.out.println("Digite um numero: ");
        int numero1 = sc.nextInt();

        System.out.println("Digite outro numero");
        int numero2 = sc.nextInt();

        while (operacao != 6) {

            System.out.println("Qual operacao deseja realizar?");
            System.out.println("1 – Soma 2 – Subtração 3 – Multiplicação 4 – Divisão 5 – Trocar valores 6 – Sair");
            operacao = sc.nextInt();

            if (operacao == 1) {
                somar(numero1, numero2);
            } else if (operacao == 2) {
                subtrair(numero1, numero2);
            } else if (operacao == 3) {
                multiplicar(numero1, numero2);
            } else if (operacao == 4) {
                dividir(numero1, numero2);
            } else if (operacao == 5) {
                System.out.println("Digite um numero: ");
                numero1 = sc.nextInt();

                System.out.println("Digite outro numero");
                numero2 = sc.nextInt();
            }
        }

        System.out.println("Fim do codigo");
        sc.close();

    }

    public static void somar(int numero1, int numero2) {
        int resp = (numero1 + numero2);
        System.out.println(resp);
    }

    public static void subtrair(int numero1, int numero2) {
        int resp = (numero1 - numero2);
        System.out.println(resp);

    }

    public static void multiplicar(int numero1, int numero2) {
        int resp = (numero1 * numero2);
        System.out.println(resp);
    }

    public static void dividir(int numero1, int numero2) {
        if (numero2 != 0) {
            int resp = (numero1 / numero2);
            System.out.println(resp);
        } else {
            System.out.println("operacao invalida, nao pode dividir por 0");
        }
    }
}
