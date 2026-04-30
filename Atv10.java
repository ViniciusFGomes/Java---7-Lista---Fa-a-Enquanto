package Lista7_Faça_Enquanto;

import java.util.Scanner;

public class Atv10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int peca=0;
        int soma=peca;
        int turno=1;
        do {
            System.out.println("Escreva a quantidade de peças produzidas no:"+turno+"°");
            peca =sc.nextInt();
            soma=soma+peca;
            turno=(turno+1);
        }
        while (turno!=6);
        soma=(soma/5);
        System.out.println("A media das peças por turno foi de:"+soma);
        sc.close();
    }
}
