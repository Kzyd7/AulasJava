package aula07;

import java.util.Scanner;

public class exerc3 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.printf("Digite um numero: ");
        int numero = scanner.nextInt();

        int resultado = Dobrar(numero);
                System.out.println("O dobro de " + numero + " é = " + Dobrar(numero));
    }
    public static int Dobrar(int numero) {

        return numero * 2;
    }
}

