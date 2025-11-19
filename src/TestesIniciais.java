import com.autoescola.model.*;
import com.autoescola.service.*;
import com.autoescola.util.JPAUtil;
import java.time.LocalDate;
import java.util.stream.Collectors;

public class TestesIniciais {

    // Services
    private static final CategoriaCNHService categoriaService = new CategoriaCNHService();
    private static final CandidatoService candidatoService = new CandidatoService();
    private static final InstrutorService instrutorService = new InstrutorService();
    private static final VeiculoService veiculoService = new VeiculoService();
    private static final ExameService exameService = new ExameService();
    private static final AgendamentoService agendamentoService = new AgendamentoService(); // Adicionado
    private static final AulaPraticaService aulaPraticaService = new AulaPraticaService(); // Adicionado

    // Variáveis para armazenar IDs criados
    private static Long idCategoriaB;
    private static Long idCandidato;
    private static Long idInstrutor;
    private static Long idVeiculo;
    private static Long idExame;
    private static Long idAgendamento; // Novo
    private static Long idAula; // Novo

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("=== INÍCIO DOS TESTES E DEMONSTRAÇÕES ===");
        System.out.println("=========================================");

        try {
            // FASE 1: CRIAÇÃO DE DEPENDÊNCIAS
            teste1_CadastrarDependenciasBase();
            teste2_CadastrarCandidato();
            teste3_CriarFluxoAgendamentoAulaExame(); // NOVO: Cria Agendamento, Aula e Exame

            // FASE 2: TESTE DE VALIDAÇÃO DE INTEGRIDADE (REMOÇÃO DE FK)
            teste4_TesteRemocaoComFalhaCandidatoEVeiculo();

            // FASE 3: LIMPEZA INVERSA DAS DEPENDÊNCIAS
            teste5_RemoverFluxoAulaExame();

            // FASE 4: REMOÇÃO LIMPA E VERIFICAÇÃO FINAL
            teste6_LimpezaFinal();

        } catch (Exception e) {
            System.err.println("\n[ERRO FATAL DURANTE A EXECUÇÃO]: " + e.getMessage());
            e.printStackTrace();
        } finally {
            JPAUtil.closeEntityManagerFactory();
            System.out.println("\n=== FIM DOS TESTES ===");
        }
    }

    private static void teste1_CadastrarDependenciasBase() {
        System.out.println("\n--- TESTE 1: CADASTRO DE DEPENDÊNCIAS BASE ---");
        // [Cria Categoria, Instrutor, Veículo]
        CategoriaCNH catB = new CategoriaCNH(); catB.setNome("B"); catB.setDescricao("Veículos de passeio.");
        categoriaService.salvar(catB);
        idCategoriaB = categoriaService.listarTodos().stream().filter(c -> c.getNome().equals("B")).collect(Collectors.toList()).get(0).getId();
        System.out.println("  ✅ Categoria B salva com ID: " + idCategoriaB);

        Instrutor instrutor = new Instrutor(); instrutor.setNome("João Mendes"); instrutor.setRegistroDetran("DETRAN123"); instrutor.setEspecialidade("Carro");
        instrutorService.salvar(instrutor);
        idInstrutor = instrutorService.listarTodos().stream().filter(i -> i.getNome().equals("João Mendes")).collect(Collectors.toList()).get(0).getId();
        System.out.println("  ✅ Instrutor salvo com ID: " + idInstrutor);

        Veiculo veiculo = new Veiculo(); veiculo.setPlaca("ABC1D23"); veiculo.setMarca("Fiat"); veiculo.setModelo("Uno"); veiculo.setStatus("Disponível");
        veiculoService.salvar(veiculo, idCategoriaB);
        idVeiculo = veiculoService.buscarPorId(veiculoService.listarTodos().get(0).getId()).getId();
        System.out.println("  ✅ Veículo salvo com ID: " + idVeiculo);
    }

    private static void teste2_CadastrarCandidato() {
        System.out.println("\n--- TESTE 2: CADASTRO DE CANDIDATO ---");
        Candidato c = new Candidato(); c.setNome("Maria Silva"); c.setCpf("123.456.789-00"); c.setDataNascimento(LocalDate.of(2000, 5, 10));
        candidatoService.salvar(c, idCategoriaB);
        idCandidato = candidatoService.listarTodos().stream().filter(can -> can.getCpf().equals("123.456.789-00")).collect(Collectors.toList()).get(0).getId();
        System.out.println("  ✅ Candidato Maria salvo com ID: " + idCandidato);
    }

    private static void teste3_CriarFluxoAgendamentoAulaExame() {
        System.out.println("\n--- TESTE 3: CRIAÇÃO DO FLUXO (AGENDAMENTO > AULA > EXAME) ---");

        // 1. Agendamento
        Agendamento agendamento = new Agendamento();
        agendamento.setTipo("Aula Prática");
        agendamento.setDataHora(java.time.LocalDateTime.now().plusDays(1));
        agendamentoService.salvar(agendamento, idCandidato);
        idAgendamento = agendamentoService.listarTodos().stream().filter(a -> a.getCandidato().getId().equals(idCandidato)).collect(Collectors.toList()).get(0).getId();
        System.out.println("  ✅ Agendamento salvo com ID: " + idAgendamento);

        // 2. Aula Prática (Depende de Agendamento, Instrutor, Veículo)
        AulaPratica aula = new AulaPratica();
        aula.setDataHora(agendamento.getDataHora());
        aula.setDuracaoHoras(1);
        aula.setStatus("Agendada");
        aulaPraticaService.salvar(aula, idAgendamento, idInstrutor, idVeiculo);
        idAula = aulaPraticaService.listarTodos().stream().filter(a -> a.getAgendamentoPai().getId().equals(idAgendamento)).collect(Collectors.toList()).get(0).getId();
        System.out.println("  ✅ Aula Prática salva com ID: " + idAula);

        // 3. Exame (Depende de Candidato, Veículo)
        Exame exame = new Exame();
        exame.setTipo("Prático");
        exame.setResultado("Pendente");
        exame.setDataExame(LocalDate.now().plusDays(10));
        exameService.salvar(exame, idCandidato, idVeiculo);
        idExame = exameService.listarTodos().stream().filter(e -> e.getCandidato().getId().equals(idCandidato)).collect(Collectors.toList()).get(0).getId();
        System.out.println("  ✅ Exame Prático salvo com ID: " + idExame);
    }

    private static void teste4_TesteRemocaoComFalhaCandidatoEVeiculo() {
        System.out.println("\n--- TESTE 4: REMOÇÃO COM VIOLAÇÃO DE FK (DEVE FALHAR) ---");

        // 1. Tentativa de remover o Candidato
        try {
            candidatoService.remover(idCandidato);
            System.out.println("  ❌ ERRO: Candidato removido indevidamente!");
        } catch (IllegalStateException e) {
            System.out.println("  ✅ SUCESSO: Remocao Candidato impedida: " + e.getMessage());
        }

        // 2. Tentativa de remover o Veículo
        try {
            veiculoService.remover(idVeiculo);
            System.out.println("  ❌ ERRO: Veículo removido indevidamente!");
        } catch (IllegalStateException e) {
            System.out.println("  ✅ SUCESSO: Remocao Veículo impedida: " + e.getMessage());
        }
    }

    private static void teste5_RemoverFluxoAulaExame() {
        System.out.println("\n--- TESTE 5: LIMPEZA INVERSA DE DEPENDÊNCIAS ---");

        // 1. Remover Exame
        exameService.remover(idExame);
        System.out.println("  ✅ Exame ID " + idExame + " removido.");

        // 2. Remover Aula Prática (depende de Agendamento)
        aulaPraticaService.remover(idAula);
        System.out.println("  ✅ Aula Prática ID " + idAula + " removida.");

        // 3. Remover Agendamento
        agendamentoService.remover(idAgendamento);
        System.out.println("  ✅ Agendamento ID " + idAgendamento + " removido.");
    }

    private static void teste6_LimpezaFinal() {
        System.out.println("\n--- TESTE 6: REMOÇÃO LIMPA FINAL ---");

        candidatoService.remover(idCandidato);
        System.out.println("  ✅ Candidato ID " + idCandidato + " removido.");

        veiculoService.remover(idVeiculo);
        System.out.println("  ✅ Veículo ID " + idVeiculo + " removido.");

        instrutorService.remover(idInstrutor);
        System.out.println("  ✅ Instrutor ID " + idInstrutor + " removido.");

        categoriaService.remover(idCategoriaB);
        System.out.println("  ✅ Categoria B removida.");
    }
}