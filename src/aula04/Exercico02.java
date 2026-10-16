package aula04;

import java.util.Scanner;

public class Exercico02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor da compra: R$ ");
        double valorCompra = scanner.nextDouble();
        double valorFinal = valorCompra;

        if (valorCompra > 100) {
            valorFinal = valorCompra * 0.90; // Aplica 10% de desconto
            System.out.println("Desconto de 10% aplicado!");
        }

        System.out.printf("Valor final a pagar: R$ %.2f%n", valorFinal);

        scanner.close();
    }
}