package atividades.lista7;

import java.util.Objects;
import java.util.Scanner;

public class atv7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int senha;
        System.out.println("Digite sua senha");

        do {
            senha= sc.nextInt();
            if (senha!=1234){
                System.out.println("Erro,tente novamente!");
            }

        }while (senha!=1234);
        System.out.println("Senha correta");
    }
}
