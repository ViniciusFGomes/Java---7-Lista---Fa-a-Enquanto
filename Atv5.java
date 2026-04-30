package Lista7_Faça_Enquanto;

import java.util.Scanner;

public class Atv5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
int umidade;
do {
    System.out.println("Ambiente inadequado(Qual a umidade atual)");
    umidade =sc.nextInt();}
while (umidade<40||umidade>60);
        System.out.println("Ambiente adequado");
        sc.close();
    }
}

