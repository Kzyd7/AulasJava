package aula06;

import java.util.Scanner;

public class exerc5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] nomes = {"Ana", "Bruno", "Carlos"};

        System.out.print("Digite o nome que deseja verificar: ");
        String nomeBusca = scanner.nextLine();

        boolean encontrado = false;
        for (String nome : nomes) {
            if (nome.equalsIgnoreCase(nomeBusca)) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("O nome '" + nomeBusca + "' ESTÁ presente no vetor.");
        } else {
            System.out.println("O nome '" + nomeBusca + "' NÃO está presente no vetor.");
        }

        scanner.close();
    }
}