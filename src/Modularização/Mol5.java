package Modularização;

import java.util.Scanner;

public class Mol5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro lado do triangulo: ");
        int ladoA = sc.nextInt();
        System.out.println("Digite o segundo lado do triangulo: ");
        int ladoB = sc.nextInt();
        System.out.println("Digite o terceiro lado do triangulo: ");
        int ladoC = sc.nextInt();

        if (ladoA + ladoB > ladoC && ladoA + ladoC > ladoB && ladoB + ladoC > ladoA) {
            triangulo(ladoA, ladoB, ladoC);
        } else {
            System.out.println("Os valores informados não formam um triângulo.");
        }

    }

    public static void triangulo(int ladoA, int ladoB, int ladoC) {
        if (ladoA == ladoB && ladoB == ladoC) {
            System.out.println("O triângulo é Equilátero.");
        } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
            System.out.println("O triângulo é Isósceles.");
        } else {
            System.out.println("O triângulo é Escaleno.");
        }
    }
}
