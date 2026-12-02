package aula07;

import java.util.Scanner;

public class exerc1{
    static void main(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                                Escreva seus dados: 
                                nome:
        """);
        String nome = scanner.nextLine();
        System.out.printf("""
                                Idade:
        """);
        int idade = scanner.nextInt();

        ImprimirDadosPessoais(nome, idade);
    }
public static void ImprimirDadosPessoais(String nome, int idade){
    System.out.println("Nome: " +nome);
    System.out.println("Idade: " +idade);
}
}
