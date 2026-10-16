package aula04;

import java.util.Scanner;

public class Exercico06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite a nota do aluno: ");
        double nota = scanner.nextDouble();

        if (nota >= 7.0) {
            System.out.println("Status: APROVADO");
        } else if (nota >= 5.0) {
            System.out.println("Status: EM RECUPERAÇÃO");
        } else {
            System.out.println("Status: REPROVADO");
        }

        scanner.close();
    }
}