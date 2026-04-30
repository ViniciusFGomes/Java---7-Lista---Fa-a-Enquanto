package Lista7_Faça_Enquanto;

import java.util.Scanner;

public class Atv2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int psi;
        int bar=0;
        do {
            System.out.println("escreva seu psi");
            psi = sc.nextInt();
            if (psi == 145) {
                bar = 10;
            }
        }
            while (bar != 10) ;
        System.out.println("Seu bar esta ideal que é:"+psi+" Psi");
sc.close();
    }
}
