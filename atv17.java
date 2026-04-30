package atividades.lista7;

import java.util.Scanner;

public class atv17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int dia;
        System.out.println("Digite o dia da manuntenção");

        do {
            dia = sc.nextInt();
            if (dia < 1 | dia > 31) {
                System.out.println("Dia invalido, digite novamente");
                System.out.println("Entre o dia correto: ");
            }

        } while (dia < 1 | dia > 31);
        System.out.println("OK");


    }
}

