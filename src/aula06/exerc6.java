package aula06;
import java.util.Scanner;
public class exerc6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[][] matriz = new int[2][2];


        System.out.println("--- Leitura dos Valores ---");
        for (int linha = 0; linha < 2; linha++) {
            for (int coluna = 0; coluna < 2; coluna++) {
                System.out.print("Digite o elemento da linha " + linha + ", coluna " + coluna + ": ");
                matriz[linha][coluna] = scanner.nextInt();
            }
        }


        System.out.println("\n--- Valores Inseridos ---");
        for (int linha = 0; linha < 2; linha++) {
            for (int coluna = 0; coluna < 2; coluna++) {
                System.out.print(matriz[linha][coluna] + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}
