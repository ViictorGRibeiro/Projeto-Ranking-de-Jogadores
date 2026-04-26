package com.example.abbrankingdejogadores;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class Main {
    public static Ranking bst = new Ranking();

    public static void main(String[] args) {
        carregarDadosIniciais("players.csv");

        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 5) {
            System.out.println("\n--- MENU RANKING ---");
            System.out.println("1. Inserir Jogador");
            System.out.println("2. Remover Jogador");
            System.out.println("3. Buscar Jogador");
            System.out.println("4. Visualizar Árvore (Gráfico)");
            System.out.println("5. Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.print("Nickname: ");
                String nick = scanner.nextLine();
                System.out.print("Ranking: ");
                int rank = scanner.nextInt();
                scanner.nextLine();
                bst.inserir(new Player(nick, rank));
                System.out.println("Inserido!");
            } else if (opcao == 2) {
                System.out.print("Nome para remover: ");
                String nick = scanner.nextLine();
                Player removido = bst.remover(nick);
                if (removido != null) System.out.println("Removido com sucesso.");
                else System.out.println("Jogador não encontrado.");
            } else if (opcao == 3) {
                System.out.print("Nome para buscar: ");
                String nick = scanner.nextLine();
                if (bst.buscar(nick)) System.out.println("Jogador encontrado na árvore!");
                else System.out.println("Jogador não encontrado.");
            } else if (opcao == 4) {
                Visualizador.launch(Visualizador.class, args);
            }
        }
        scanner.close();
    }

    private static void carregarDadosIniciais(String arquivo) {
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split(",");
                if (partes.length == 2) {
                    bst.inserir(new Player(partes[0].trim(), Integer.parseInt(partes[1].trim())));
                }
            }
            System.out.println("Dados do CSV carregados com sucesso!");
        } catch (Exception e) {
            System.err.println("Aviso: players.csv não encontrado ou erro na leitura.");
        }
    }
}