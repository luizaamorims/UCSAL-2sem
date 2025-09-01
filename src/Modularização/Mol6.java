package Modularização;

import java.util.Scanner;

public class Mol6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o primeiro lado do triangulo: ");
        int ladoA = sc.nextInt();
        System.out.println("Digite o segundo lado do triangulo: ");
        int ladoB = sc.nextInt();
        System.out.println("Digite o terceiro lado do triangulo: ");
        int ladoC = sc.nextInt();
        boolean resp1;
        resp1 = triangulo(ladoA, ladoB, ladoC);
        System.out.println(resp1);
        classificacao(ladoA, ladoB, ladoC);


    }
    public static boolean triangulo(int ladoA, int ladoB, int ladoC) {
        if (ladoA + ladoB > ladoC && ladoA + ladoC > ladoB && ladoB + ladoC > ladoA) {
            return true;
        } else {
            return false;
        }
    }

    public static void classificacao(int ladoA, int ladoB, int ladoC) {
        if (ladoA == ladoB && ladoB == ladoC) {
            System.out.println("O triângulo é Equilátero.");
        } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
            System.out.println("O triângulo é Isósceles.");
        } else {
            System.out.println("O triângulo é Escaleno.");
        }
    }
}
