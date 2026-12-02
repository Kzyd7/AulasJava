package aula05;
import java.util.Scanner;
public class exerci05 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double soma = 0;

        for (int i = 1; i <= 5; i++) {
            System.out.print("Digite a " + i + "ª nota: ");
            double nota = scanner.nextDouble();
            soma += nota;
        }

        double media = soma / 5;
        System.out.printf("A média final do aluno é: %.2f\n", media);

        scanner.close();
    }
}

