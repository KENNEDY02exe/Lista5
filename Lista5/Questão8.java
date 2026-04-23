package Lista5;

import java.util.Scanner;

public class Questão8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contador;

        double soma,media,nota;
        soma=0;
         contador=0;

         System.out.println("DIgite 5 notas e no final calcule a media aritimetica");
         while (contador<5) {
             System.out.println("digite a nota do aluno(A)");
             nota = sc.nextDouble();
             soma = soma + nota;
             contador = contador + 1;
         }
         media=soma/5;
        System.out.println("a nota do aluno é media" + media);
        sc.close();










    }
}
