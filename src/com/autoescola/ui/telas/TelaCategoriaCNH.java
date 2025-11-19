package com.autoescola.ui.telas;

import com.autoescola.model.CategoriaCNH;
import com.autoescola.service.CategoriaCNHService;
import java.util.Scanner;

public class TelaCategoriaCNH {
    private final Scanner scanner;
    private final CategoriaCNHService service;

    public TelaCategoriaCNH(Scanner scanner) {
        this.scanner = scanner;
        this.service = new CategoriaCNHService();
    }

    public void exibirMenu() {
        while (true) {
            System.out.println("\n--- Gestão de Categorias CNH ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar Todas");
            System.out.println("3. Remover por ID");
            System.out.println("0. Voltar");
            System.out.print("Opção: ");

            String opcao = scanner.nextLine();
            if (opcao.equals("0")) break;

            try {
                switch (opcao) {
                    case "1": cadastrar(); break;
                    case "2": listar(); break;
                    case "3": remover(); break;
                    default: System.out.println("Opção inválida.");
                }
            } catch (Exception e) {
                System.err.println("ERRO NA OPERAÇÃO: " + e.getMessage());
            }
        }
    }

    private void cadastrar() {
        System.out.print("Nome da Categoria (Ex: B): ");
        String nome = scanner.nextLine();
        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        CategoriaCNH c = new CategoriaCNH();
        c.setNome(nome);
        c.setDescricao(descricao);

        service.salvar(c);
        System.out.println("✅ Categoria CNH cadastrada com sucesso!");
    }

    private void listar() {
        System.out.println("\n--- Lista de Categorias CNH ---");
        for (CategoriaCNH c : service.listarTodos()) {
            System.out.printf("ID: %d | Nome: %s | Descrição: %s%n",
                    c.getId(), c.getNome(), c.getDescricao());
        }
    }

    private void remover() {
        System.out.print("ID da Categoria para Remover: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            service.remover(id);
            System.out.println("✅ Categoria ID " + id + " removida.");
        } catch (NumberFormatException e) {
            System.err.println("ID deve ser um número.");
        }
    }
}