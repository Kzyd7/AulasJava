package aula04;

import java.util.Scanner;

public class Exercico05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o total de horas trabalhadas: ");
        double horasTrabalhadas = scanner.nextDouble();

        System.out.print("Digite o valor pago por hora normal: R$ ");
        double valorHora = scanner.nextDouble();

        if (horasTrabalhadas > 40) {
            double horasExtras = horasTrabalhadas - 40;
            double valorHoraExtra = valorHora * 1.5; // 50% de acréscimo
            double totalHorasExtras = horasExtras * valorHoraExtra;

            System.out.printf("Horas extras realizadas: %.1f horas%n", horasExtras);
            System.out.printf("Valor a ser pago pelas horas extras: R$ %.2f%n", totalHorasExtras);
        } else {
            System.out.println("Não foram realizadas horas extras.");
        }

        scanner.close();
    }
}