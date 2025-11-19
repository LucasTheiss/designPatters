package com.autoescola.ui.telas;

import com.autoescola.model.AulaPratica;
import com.autoescola.service.AulaPraticaService;
import com.autoescola.service.AgendamentoService;
import com.autoescola.service.InstrutorService;
import com.autoescola.service.VeiculoService;
import java.util.Scanner;

public class TelaAulaPratica {
    private final Scanner scanner;
    private final AulaPraticaService service;

    private final AgendamentoService agendamentoService;
    private final InstrutorService instrutorService;
    private final VeiculoService veiculoService;

    public TelaAulaPratica(Scanner scanner) {
        this.scanner = scanner;
        this.service = new AulaPraticaService();
        this.agendamentoService = new AgendamentoService();
        this.instrutorService = new InstrutorService();
        this.veiculoService = new VeiculoService();
    }

    public void exibirMenu() {
        while (true) {
            System.out.println("\n--- Gestão de Aulas Práticas ---");
            System.out.println("1. Agendar Nova");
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
        // Exibe listas para FKs
        agendamentoService.listarTodos().forEach(a -> System.out.printf("  [ID Agend: %d - %s]%n", a.getId(), a.getTipo()));
        System.out.print("ID do Agendamento pai: ");
        Long agendamentoId = Long.parseLong(scanner.nextLine());

        instrutorService.listarTodos().forEach(i -> System.out.printf("  [ID Instrutor: %d - %s]%n", i.getId(), i.getNome()));
        System.out.print("ID do Instrutor: ");
        Long instrutorId = Long.parseLong(scanner.nextLine());

        veiculoService.listarTodos().forEach(v -> System.out.printf("  [ID Veículo: %d - %s]%n", v.getId(), v.getPlaca()));
        System.out.print("ID do Veículo: ");
        Long veiculoId = Long.parseLong(scanner.nextLine());

        System.out.print("Duração (horas): ");
        Integer duracao = Integer.parseInt(scanner.nextLine());

        AulaPratica ap = new AulaPratica();
        ap.setDuracaoHoras(duracao);
        ap.setStatus("Agendada");

        service.salvar(ap, agendamentoId, instrutorId, veiculoId);
        System.out.println("✅ Aula Prática agendada com sucesso!");
    }

    private void listar() {
        System.out.println("\n--- Lista de Aulas Práticas ---");
        for (AulaPratica ap : service.listarTodos()) {
            String instrutorNome = ap.getInstrutor() != null ? ap.getInstrutor().getNome() : "N/A";
            String veiculoPlaca = ap.getVeiculoUtilizado() != null ? ap.getVeiculoUtilizado().getPlaca() : "N/A";
            System.out.printf("ID: %d | Instrutor: %s | Veículo: %s | Status: %s%n",
                    ap.getId(), instrutorNome, veiculoPlaca, ap.getStatus());
        }
    }

    private void remover() {
        System.out.print("ID da Aula Prática para Remover: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            service.remover(id);
            System.out.println("✅ Aula Prática ID " + id + " removida.");
        } catch (NumberFormatException e) {
            System.err.println("ID deve ser um número.");
        }
    }
}