package com.autoescola.ui.telas;

import com.autoescola.model.Agendamento;
import com.autoescola.model.Candidato;
import com.autoescola.service.AgendamentoService;
import com.autoescola.service.CandidatoService;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class TelaAgendamento {
    private final Scanner scanner;
    private final AgendamentoService service;
    private final CandidatoService candidatoService;
    private static final DateTimeFormatter DATETIME_FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public TelaAgendamento(Scanner scanner) {
        this.scanner = scanner;
        this.service = new AgendamentoService();
        this.candidatoService = new CandidatoService();
    }

    public void exibirMenu() {
        while (true) {
            System.out.println("\n--- Gestão de Agendamentos ---");
            System.out.println("1. Agendar Novo");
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
        // Exibe candidatos para FK
        candidatoService.listarTodos().forEach(c -> System.out.printf("  [ID: %d - %s]%n", c.getId(), c.getNome()));
        System.out.print("ID do Candidato: ");
        Long candidatoId = Long.parseLong(scanner.nextLine());

        System.out.print("Tipo (Ex: Teórica, Prática): ");
        String tipo = scanner.nextLine();
        System.out.print("Data e Hora (dd/MM/yyyy HH:mm): ");
        LocalDateTime dataHora = LocalDateTime.parse(scanner.nextLine(), DATETIME_FORMATTER);

        Agendamento a = new Agendamento();
        a.setTipo(tipo);
        a.setDataHora(dataHora);

        service.salvar(a, candidatoId);
        System.out.println("✅ Agendamento salvo com sucesso!");
    }

    private void listar() {
        System.out.println("\n--- Lista de Agendamentos ---");
        for (Agendamento a : service.listarTodos()) {
            String candidatoNome = a.getCandidato() != null ? a.getCandidato().getNome() : "N/A";
            System.out.printf("ID: %d | Tipo: %s | Data: %s | Candidato: %s%n",
                    a.getId(), a.getTipo(), a.getDataHora().format(DATETIME_FORMATTER), candidatoNome);
        }
    }

    private void remover() {
        System.out.print("ID do Agendamento para Remover: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            service.remover(id);
            System.out.println("✅ Agendamento ID " + id + " removido.");
        } catch (NumberFormatException e) {
            System.err.println("ID deve ser um número.");
        }
    }
}