package aula06;
import java.util.Scanner;

public class exerc3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean[] valores = new boolean[8];
        int contadorTrue = 0;

        for (int i = 0; i < valores.length; i++) {
            System.out.print("Digite o valor da posição " + i + " (true/false): ");
            valores[i] = scanner.nextBoolean();
            if (valores[i]) {
                contadorTrue++;
            }
        }

        System.out.println("Quantidade de valores 'true' inseridos: " + contadorTrue);
        scanner.close();
    }
}