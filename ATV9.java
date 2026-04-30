package atividades.lista7;

import java.util.Scanner;

public class ATV9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name1,name2;
        System.out.println("Digite seu Crachá");

        do {
            name1 =sc.next();
            if (!name1.equals("SENAI")) {
                System.out.println("Erro,tente novamente!");
            }

        }while (!name1.equals("SENAI"));
        System.out.println("Coloque seu nome de usuario");
        name2= sc.next();
        System.out.println("Bem vindo "+ name2);
    }
}
