package aula07;

import java.util.Scanner;

public class exerc6 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um numero: ");

        int numero = scanner.nextInt();
        boolean resultado = VerificarParImpar(numero);
        System.out.println("O resultado é : " +resultado);


    }
     static boolean VerificarParImpar(int numero){
         if (numero % 2 == 0){
             return true;
         }else{
             return false;
         }



     }
}

