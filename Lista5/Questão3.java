package Lista5;

import java.util.Scanner;

public class Questão3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;

        numero = 0;

        while (numero != 101){
            if (numero % 2 == 0){
                System.out.println(numero);
            }
            numero = numero + 1;
        }
        sc.close();
    }
}
