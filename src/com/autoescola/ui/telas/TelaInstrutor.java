package com.autoescola.ui.telas;

import com.autoescola.model.Instrutor;
import com.autoescola.service.InstrutorService;
import java.util.Scanner;

public class TelaInstrutor {
    private final Scanner scanner;
    private final InstrutorService service;

    public TelaInstrutor(Scanner scanner) {
        this.scanner = scanner;
        this.service = new InstrutorService();
    }

    public void exibirMenu() {
        while (true) {
            System.out.println("\n--- Gestão de Instrutores ---");
            System.out.println("1. Cadastrar");
            System.out.println("2. Listar Todos");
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
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Registro DETRAN: ");
        String registro = scanner.nextLine();
        System.out.print("Especialidade (Carro/Moto): ");
        String especialidade = scanner.nextLine();

        Instrutor i = new Instrutor();
        i.setNome(nome);
        i.setRegistroDetran(registro);
        i.setEspecialidade(especialidade);

        service.salvar(i);
        System.out.println("✅ Instrutor cadastrado com sucesso!");
    }

    private void listar() {
        System.out.println("\n--- Lista de Instrutores ---");
        for (Instrutor i : service.listarTodos()) {
            System.out.printf("ID: %d | Nome: %s | Registro: %s | Especialidade: %s%n",
                    i.getId(), i.getNome(), i.getRegistroDetran(), i.getEspecialidade());
        }
    }

    private void remover() {
        System.out.print("ID do Instrutor para Remover: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            service.remover(id);
            System.out.println("✅ Instrutor ID " + id + " removido.");
        } catch (NumberFormatException e) {
            System.err.println("ID deve ser um número.");
        }
    }
}