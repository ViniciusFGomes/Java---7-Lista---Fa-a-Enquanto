package atividades.lista7;

import java.util.Scanner;

public class atv15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hora, missao;
        System.out.println("Digite o tempo da missão em horas");
        hora = 0;
        do {

            missao = sc.nextInt();
            hora = missao + hora;
        } while (hora < 20);


        }
    }

