package Lista5;

import java.util.Scanner;

public class Questão9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int número, soma;
        número = 1;
        soma = 0;
        System.out.println("Calcule a soma dos números pares de 1 a 50");
        System.out.print("Pressione ENTER para continuar...");
        sc.nextLine(); // só para interação

        while (número <=50) {
            if (número % 2 == 0) {
                soma = soma + número;
            }
            número =  número+1;

        }
        System.out.println("A soma dos números pares de 1 a 50 é"+soma);



    }
}
