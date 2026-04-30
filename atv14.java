package atividades.lista7;

import java.util.Scanner;

public class atv14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int carga, peso;
        System.out.println("Digite o peso");
        carga = 0;

        do {
            peso = sc.nextInt();
            carga = peso + carga;

        }while (carga < 1000);


    }
}
