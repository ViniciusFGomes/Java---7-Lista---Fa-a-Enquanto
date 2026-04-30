package atividades.lista7;

import java.util.Scanner;

public class atv20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String relatorio;
        int cont1 = 0;
        int cont2 = 0;
        int peca = 0;
        int porc,calc;
        System.out.println("Digite se a peça esta ok ou com defeito");
        do {
            relatorio = sc.next();

            if (relatorio.equals("ok")) {
                cont1++;
            } else  if (relatorio.equals("defeito")) {
                cont2++;
            }
                System.out.println("Digite novamente");
                peca++;
                calc=cont2 * 2;
                porc=calc /100;


        } while (peca < 50);
        System.out.println("OK:"+cont1);
        System.out.println("defet:"+cont2);
        System.out.println("porcentagem de perdas: "+ calc + "%");
    }
}