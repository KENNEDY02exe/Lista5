package Lista5;

import java.util.Scanner;

public class Questão5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero, limite, resultado;

        System.out.println("Digite até quantos múltiplos de 5: ");
        limite = sc.nextInt();

        numero = 0;

        while (limite + 1 != numero){
            resultado = numero * 5;
            System.out.println("5 * "+numero+" = "+resultado);
            numero = numero + 1;
        }
        sc.close();


    }
}
