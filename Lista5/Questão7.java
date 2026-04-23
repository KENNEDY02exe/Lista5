package Lista5;

import java.util.Scanner;

public class Questão7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, soma, n;

        soma = 0;
        numero = 0;

        System.out.println("Digite um número e veja a soma de 1 até ele: ");
        n = sc.nextInt();

        while (numero != n + 1){
            soma = soma + numero;
            numero = numero + 1;
        }
        sc.close();

        System.out.println("Soma dos 10 primeiros números: "+soma);
    }
}
