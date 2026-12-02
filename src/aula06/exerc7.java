package aula06;

import java.util.Scanner;

public class exerc7 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int [][]numeros = new int[3][3];

        System.out.println("Preencha as linhas com números inteiros:");
        System.out.println("(Digite nove números,a cada numero de enter para o proximo número.)");
        int soma = 0;

        for(int linha = 0 ;linha< 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                numeros[linha][coluna] = scanner.nextInt();
                soma +=numeros[linha][coluna];
            }
        }
        System.out.println("A soma dos numeros inteiros é: " +soma);
        scanner.close();
    }
}
