package Lista7_Faça_Enquanto;

import java.util.Scanner;

public class Atv13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int prod;
        int total;
        int temp;
        int maquina=1;
        do {
            System.out.println("Escreva o tempo total da maquina "+maquina);
            temp=sc.nextInt();
            System.out.println("Agora escreva o tempo de produção");
            prod=sc.nextInt();
            total=prod/temp;
            System.out.println("A disponibilidade da maquina "+maquina+" e de: "+total);
            maquina++;
        }
        while (maquina<4);
        sc.close();

    }
}
