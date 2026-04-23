package Lista5;

import java.util.Scanner;

public class Questão10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador, número, resultado;
        System.out.println("Insira a tabuda do número 7 de 1 a 10");
        System.out.println("Para continuar aperte qualquer tecla");
        número = 7;
        contador = 1;
        while (contador <= 10) {
            resultado = número * contador;
            System.out.println(número + " x " + contador + " = " + resultado);
            contador = contador + 1;

        }
        sc.close();
    }



}
