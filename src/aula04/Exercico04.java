package aula04;
import java.util.Scanner;

public class Exercico04 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor das vendas: R$ ");
        double vendas = scanner.nextDouble();
        double comissao;

        if (vendas < 1000) {
            comissao = vendas * 0.05;
        } else if (vendas <= 5000) {
            comissao = vendas * 0.10;
        } else {
            comissao = vendas * 0.15;
        }

        System.out.printf("Valor da comissão: R$ %.2f%n", comissao);

        scanner.close();
    }
}