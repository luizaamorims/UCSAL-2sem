package Modularização;

import java.util.Scanner;

public class Mol9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] mat1 = new int[10][10];

        System.out.println("digite uma matriz 10x10");

        for (int i = 0; i < mat1.length; i++) {
            for (int j = 0; j < mat1[i].length; j++) {
                mat1[i][j] = sc.nextInt();
            }
        }

        diagonal(mat1);
    }

    public static void diagonal(int[][] mat1) {
        for (int i = 0; i < mat1.length; i++) {
            for (int j = 0; j < mat1[i].length; j++) {
                if (i == j) {
                    System.out.println((mat1[i][j]));
                }

            }

        }
    }
}
