package com.autoescola.ui;

import com.autoescola.ui.telas.*;
import com.autoescola.util.JPAUtil;
import java.util.Scanner;

public class MenuPrincipal {

    // O Scanner é compartilhado entre o Menu Principal e as Telas de CRUD
    private final Scanner scanner = new Scanner(System.in);

    public void iniciar() {
        System.out.println("==================================================");
        System.out.println("  🚗 SISTEMA DETRAN / AUTOESCOLA (CLI) 🚗  ");
        System.out.println("==================================================");

        while (true) {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1. Candidatos");
            System.out.println("2. Instrutores");
            System.out.println("3. Veículos");
            System.out.println("4. Categorias CNH");
            System.out.println("5. Agendamentos");
            System.out.println("6. Aulas Práticas");
            System.out.println("7. Exames");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");

            String opcao = scanner.nextLine();

            if (opcao.equals("0")) {
                JPAUtil.closeEntityManagerFactory();
                System.out.println("Encerrando sistema.");
                break;
            }

            try {
                switch (opcao) {
                    case "1": new TelaCandidato(scanner).exibirMenu(); break;
                    case "2": new TelaInstrutor(scanner).exibirMenu(); break;
                    case "3": new TelaVeiculo(scanner).exibirMenu(); break;
                    case "4": new TelaCategoriaCNH(scanner).exibirMenu(); break;
                    case "5": new TelaAgendamento(scanner).exibirMenu(); break;
                    case "6": new TelaAulaPratica(scanner).exibirMenu(); break;
                    case "7": new TelaExame(scanner).exibirMenu(); break;
                    default: System.out.println("Opção inválida!");
                }
            } catch (Exception e) {
                // Captura erros da camada de serviço ou DAO e exibe no terminal
                System.err.println("ERRO INESPERADO: " + e.getMessage());
            }
        }
    }
}