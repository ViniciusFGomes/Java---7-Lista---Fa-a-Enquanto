package Lista7_Faça_Enquanto;

import java.util.Scanner;

public class Atv4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nivel;
        do {
            System.out.println("Digite o nivel do tanque");

            nivel = sc.nextInt();
            System.out.println("O nivel esta em "+nivel+"%");
            System.out.println("Enchendo...");
        }
        while (nivel < 80);
        sc.close();
    }
}
