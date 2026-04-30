package atividades.lista7;

import java.util.Objects;
import java.util.Scanner;

public class atv6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name;
        System.out.println("Digite seu usuario");

        do {
            name=sc.next();
            if (!Objects.equals(name, "Admin")) {
                System.out.println("Erro,tente novamente!");
            }

        }while (!name.equals("Admin"));
        System.out.println("Usuario correto bem vindo");
    }

}
