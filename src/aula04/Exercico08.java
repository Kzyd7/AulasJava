package aula04;

import java.util.Scanner;

public class Exercico08 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a avaliação de desempenho (1 a 5): ");
        int avaliacao = scanner.nextInt();

        switch (avaliacao) {
            case 1:
                System.out.println("Desempenho: Precisa melhorar");
                break;
            case 2:
                System.out.println("Desempenho: Abaixo da média");
                break;
            case 3:
                System.out.println("Desempenho: Média");
                break;
            case 4:
                System.out.println("Desempenho: Acima da média");
                break;
            case 5:
                System.out.println("Desempenho: Excelente");
                break;
            default:
                System.out.println("Nota de avaliação inválida! Digite um valor entre 1 e 5.");
                break;
        }

        scanner.close();
    }
}