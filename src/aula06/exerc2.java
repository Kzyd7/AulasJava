package aula06;

import java.util.Scanner;
public class exerc2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] caracteres = {"A", "B", "C", "D", "E", "F"};

        System.out.print("Digite uma letra para pesquisar: ");
        String letra = scanner.next();

        boolean encontrado = false;
        for (int i = 0; i < caracteres.length; i++) {
            if (caracteres[i].equalsIgnoreCase(letra)) {
                System.out.println("Letra '" + letra + "' encontrada no índice: " + i);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("A letra '" + letra + "' não está presente no vetor.");
        }

        scanner.close();
    }
}