package com.autoescola.ui.telas;

import com.autoescola.model.Candidato;
import com.autoescola.service.CandidatoService;
import com.autoescola.service.CategoriaCNHService; // Necessário para FK
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TelaCandidato {
    private final Scanner scanner;
    private final CandidatoService service;
    private final CategoriaCNHService categoriaService;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public TelaCandidato(Scanner scanner) {
        this.scanner = scanner;
        this.service = new CandidatoService();
        this.categoriaService = new CategoriaCNHService();
    }

    public void exibirMenu() {
        while (true) {
            System.out.println("\n--- Gestão de Candidatos ---");
            System.out.println("1. Cadastrar Novo");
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
        System.out.print("CPF: ");
        String cpf = scanner.nextLine();
        System.out.print("Data Nasc. (dd/MM/yyyy): ");
        LocalDate dataNasc = LocalDate.parse(scanner.nextLine(), DATE_FORMATTER);

        // Exibe categorias disponíveis para FK
        categoriaService.listarTodos().forEach(c -> System.out.printf("  [ID: %d - %s]%n", c.getId(), c.getNome()));
        System.out.print("ID da Categoria CNH Pretendida: ");
        Long categoriaId = Long.parseLong(scanner.nextLine());

        Candidato c = new Candidato();
        c.setNome(nome);
        c.setCpf(cpf);
        c.setDataNascimento(dataNasc);

        service.salvar(c, categoriaId);
        System.out.println("✅ Candidato cadastrado com sucesso!");
    }

    private void listar() {
        System.out.println("\n--- Lista de Candidatos ---");
        for (Candidato c : service.listarTodos()) {
            String catNome = c.getCategoriaPretendida() != null ? c.getCategoriaPretendida().getNome() : "N/A";
            System.out.printf("ID: %d | Nome: %s | CPF: %s | Categoria: %s%n",
                    c.getId(), c.getNome(), c.getCpf(), catNome);
        }
    }

    private void remover() {
        System.out.print("ID do Candidato para Remover: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            service.remover(id);
            System.out.println("✅ Candidato ID " + id + " removido.");
        } catch (NumberFormatException e) {
            System.err.println("ID deve ser um número.");
        }
    }
}