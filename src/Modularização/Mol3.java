package Modularização;

import java.util.Scanner;

public class Mol3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite sua idade: ");
        int idade = sc.nextInt();

        String resposta = voto(idade);
        System.out.println(resposta);

    }

    public static String voto(int idade) {
        if (idade <= 15) {
            return "Sem permissao para votar";
        } else if (idade >= 16 && idade <= 17 || idade > 65) {
            return "Voto facultativo";

        } else {
            return "Voto obrigatório";
        }
    }
}
