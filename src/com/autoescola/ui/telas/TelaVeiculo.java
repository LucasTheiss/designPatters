package com.autoescola.ui.telas;

import com.autoescola.model.Veiculo;
import com.autoescola.service.VeiculoService;
import com.autoescola.service.CategoriaCNHService;
import java.util.Scanner;

public class TelaVeiculo {
    private final Scanner scanner;
    private final VeiculoService service;
    private final CategoriaCNHService categoriaService;

    public TelaVeiculo(Scanner scanner) {
        this.scanner = scanner;
        this.service = new VeiculoService();
        this.categoriaService = new CategoriaCNHService();
    }

    public void exibirMenu() {
        while (true) {
            System.out.println("\n--- Gestão de Veículos ---");
            System.out.println("1. Cadastrar Veículo");
            System.out.println("2. Listar Veículos");
            System.out.println("3. Remover Veículo");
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
        System.out.print("Placa: ");
        String placa = scanner.nextLine();
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Modelo: ");
        String modelo = scanner.nextLine();

        // Exibe categorias disponíveis para FK
        categoriaService.listarTodos().forEach(c -> System.out.printf("  [ID: %d - %s]%n", c.getId(), c.getNome()));
        System.out.print("ID da Categoria CNH do Veículo: ");
        Long categoriaId = Long.parseLong(scanner.nextLine());

        Veiculo v = new Veiculo();
        v.setPlaca(placa);
        v.setMarca(marca);
        v.setModelo(modelo);
        v.setStatus("Disponível");

        service.salvar(v, categoriaId);
        System.out.println("✅ Veículo salvo com sucesso!");
    }

    private void listar() {
        System.out.println("\n--- Lista de Veículos ---");
        for (Veiculo v : service.listarTodos()) {
            String catNome = v.getCategoria() != null ? v.getCategoria().getNome() : "N/A";
            System.out.printf("ID: %d | Placa: %s | %s %s | Categoria: %s%n",
                    v.getId(), v.getPlaca(), v.getMarca(), v.getModelo(), catNome);
        }
    }

    private void remover() {
        System.out.print("ID do Veículo para Remover: ");
        try {
            Long id = Long.parseLong(scanner.nextLine());
            service.remover(id);
            System.out.println("✅ Veículo ID " + id + " removido.");
        } catch (NumberFormatException e) {
            System.err.println("ID deve ser um número.");
        }
    }
}