package Lista7_Faça_Enquanto;

import java.util.Scanner;

public class Atv12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int defeitos = 0;
        int ok = 0;
        String peca;
        int defet = 0;
        do {
            System.out.println("Escreva se a peça esta ok ou defeito");
            peca = sc.next();
            if (!peca.equals("ok")) {
                defet++;
            }
            System.out.println("Os numeros de defeitos das peças e de: "+defet);
        }
        while (defet < 5);
        System.out.println("Chegamos ao limite pois o numero de defeitos chegaram a 5");
        sc.close();
    }
}

