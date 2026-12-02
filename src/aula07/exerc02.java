package aula07;

import java.util.Scanner;

public class exerc02 {
    public class exerc2 {
        static void main() {
            Scanner scanner = new Scanner(System.in);
            System.out.printf("Digite o lado da quadrado: ");
            int lado = scanner.nextInt();

            int AreadoQuadrado = CalcularAreadoQuadrado(lado);
            System.out.println("Area do quadrado = " + AreadoQuadrado);

        }

        public static int CalcularAreadoQuadrado(int lado) {

            return lado * lado;
        }
    }
}