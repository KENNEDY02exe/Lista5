package Lista5;

import java.util.Scanner;

public class Questão6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, soma;

        soma = 0;
        numero = 0;

        while (numero != 11){
            soma = soma + numero;
            numero = numero + 1;
        }
        sc.close();

        System.out.println("Soma dos 10 primeiros números: "+soma);
    }
}
