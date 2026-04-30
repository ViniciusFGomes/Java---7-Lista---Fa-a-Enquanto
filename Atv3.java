package Lista7_Faça_Enquanto;

public class Atv3 {
    public static void main(String[] args) {
        int soma;
        int peca;
        int total;
        peca = 1;
        soma = peca;
        System.out.println("sera feita a soma das peças de 1 ate 50 ");
        do {
            peca = peca + 1;
            total = soma + peca;
            System.out.println("a contagem de paças esta em " + total);
        }
        while (total != 50);
        System.out.println(total);
    }
}
