package com.autoescola.ui.telas;

import com.autoescola.model.Exame;
import com.autoescola.service.ExameService;
import com.autoescola.service.CandidatoService;
import com.autoescola.service.VeiculoService;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TelaExame {
    private final Scanner scanner;
    private final ExameService service;
    private final CandidatoService candidatoService;
    private final VeiculoService veiculoService;
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public TelaExame(Scanner scanner) {
        this.scanner = scanner;
        this.service = new ExameService();
        this.candidatoService = new CandidatoService();
        this.veiculoService = new VeiculoService();
    }

    public void exibirMenu() {
        while (true) {
            System.out.println("\n--- Gestão de Exames ---");
            System.out.println("1. Registrar Novo Exame");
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
        candidatoService.listarTodos().forEach(c -> System.out.printf("  [ID Candidato: %d - %s]%n", c.getId(), c.getNome()));
        System.out.print("ID do Candidato: ");
        Long candidatoId = Long.parseLong(scanner.nextLine());

        System.out.print("Tipo (Teórico/Prático): ");
        String tipo = scanner.nextLine();

        Long veiculoId = null;
        if (tipo.equalsIgnoreCase("Prático")) {
            veiculoService.listarTodos().forEach(v -> System.out.printf("  [ID Veículo: %d - %s]%n", v.getId(), v.getPlaca()));
            System.out.print("ID do Veículo (Obrigatório para Prático): ");
            veiculoId = Long.parseLong(scanner.nextLine());
        }

        System.out.print("Resultado (Aprovado/Reprovado/Pendente): ");
        String resultado = scanner.nextLine();
        System.out.print("Data do Exame (dd/MM/yyyy): ");
        LocalDate data = LocalDate.parse(scanner.nextLine(), DATE_FORMATTER);

        Exame e = new Exame();
        e.setTipo(tipo);
        e.setResultado(resultado);
        e.setDataExame(data);

        service.salvar(e, candidatoId, veiculoId);
        System.out.println("✅ Exame de " + tipo + " salvo com sucesso!");
    }

    private void listar() {
        System.out.println("\n--- Lista de Exames ---");
        for (Exame e : service.listarTodos()) {
            String veiculo = (e.getVeiculoUsado() != null) ? " | Veículo: " + e.getVeiculoUsado().getPlaca() : "";
            String candidato = e.getCandidato() != null ? e.getCandidato().getNome() : "N/A";
            System.out.printf("ID: %d | Candidato: %s | Tipo: %s | Resultado: %s%s%n",
                    e.getId(), candidato, e.getTipo(), e.getResultado(), veiculo);
        }
    }

    private void remover() {
        System.out.print("ID do Exame para Remover: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            service.remover(id);
            System.out.println("✅ Exame ID " + id + " removido.");
        } catch (NumberFormatException e) {
            System.err.println("ID deve ser um número.");
        }
    }
}