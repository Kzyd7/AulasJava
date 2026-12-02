package aula07;

import java.util.Scanner;

public class exerc4 {
    static void main(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a temperatura em celsius: ");
        double celsius = scanner.nextDouble();

        double fahrenheit = CalcularTemp(celsius);
        System.out.println("O valor de " +celsius+ " graus celsius é igual a " +fahrenheit+ " em fahrenheit" );
    }
    public static double CalcularTemp(double celsius){
        return celsius * 1.8 +32;
    }
}
