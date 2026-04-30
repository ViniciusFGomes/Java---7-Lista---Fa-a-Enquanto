package atividades.lista7;

import java.util.Scanner;

public class atv18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int peca;
        System.out.println("De o lance na peça.");
        do {
            peca= sc.nextInt();
            if (peca<50.0){
                System.out.println("lance menor que a reserva,lance novamente.");
            }

        }while (peca<50.0);
        System.out.println("lance maior que a reserva.");

    }
}
