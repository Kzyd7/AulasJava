package Desafio;

import java.util.Scanner;

public class Desafio {

    static String[][] usuarios = new String[5][2];
    static int total = 0;
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n1-Cadastrar | 2-Consultar | 3-Atualizar | 4-Deletar | 5-Sair");
            System.out.print("Opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                cadastrar();
            } else if (opcao == 2) {
                consultar();
            } else if (opcao == 3) {
                atualizar();
            } else if (opcao == 4) {
                deletar();
            }
        }
        System.out.println("Programa encerrado.");
    }

    public static void cadastrar() {
        if (total < usuarios.length) {
            System.out.print("Nome: ");
            usuarios[total][0] = sc.nextLine();

            System.out.print("E-mail: ");
            usuarios[total][1] = sc.nextLine();

            total++;
            System.out.println("Cadastrado!");
        } else {
            System.out.println("Lista cheia!");
        }
    }

    public static void consultar() {
        System.out.println("\nID | NOME | E-MAIL");
        for (int i = 0; i < total; i++) {
            System.out.println(i + "  | " + usuarios[i][0] + " | " + usuarios[i][1]);
        }
    }


    public static void atualizar() {
        consultar(); // Reaproveita a função de listar
        System.out.print("Digite o ID para atualizar: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id >= 0 && id < total) {
            System.out.print("Novo Nome: ");
            usuarios[id][0] = sc.nextLine();

            System.out.print("Novo E-mail: ");
            usuarios[id][1] = sc.nextLine();

            System.out.println("Atualizado!");
        } else {
            System.out.println("ID inválido!");
        }
    }


    public static void deletar() {
        consultar(); // Reaproveita a função de listar
        System.out.print("Digite o ID para deletar: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (id >= 0 && id < total) {
            // Puxa os registros de baixo para cobrir o espaço deletado
            for (int i = id; i < total - 1; i++) {
                usuarios[i][0] = usuarios[i + 1][0];
                usuarios[i][1] = usuarios[i + 1][1];
            }
            total--;
            System.out.println("Deletado!");
        } else {
            System.out.println("ID inválido!");
        }
    }
}