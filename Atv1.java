package Lista7_Faça_Enquanto;

import java.util.Scanner;

public class Atv1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int temp;
        do {
            System.out.println("Digite a temperatura");
            System.out.println("Coloca a temperatura ate 180°");
            temp = sc.nextInt();


        } while (temp < 180);
        System.out.println("A temperatura atual é de:" + temp + "C°");
sc.close();
    }
}

