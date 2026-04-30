package Lista7_Faça_Enquanto;

import java.util.Scanner;

public class Atv11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int kwh=0;
        int soma =kwh;
        do {System.out.println("Qual e o consumo de energia?");
         kwh= sc.nextInt();
         soma=soma+kwh;
        System.out.println("consumo de energia esta em " + soma);}
        while (soma < 500) ;
        sc.close();
    }
}
