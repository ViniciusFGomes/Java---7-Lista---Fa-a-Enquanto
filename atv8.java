package atividades.lista7;

import java.util.Scanner;

public class atv8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bot;
        System.out.println("Coloque os status (0 para OK,1 para EMERGÊNCIA).");

        do {
            bot= sc.nextInt();
            if (bot==0){
                System.out.println("Status OK");
            }

        }while (bot!=1);
        System.out.println("EMERGENCIA");
    }
}
