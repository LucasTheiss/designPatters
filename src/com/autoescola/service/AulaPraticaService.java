package com.autoescola.service;

import com.autoescola.dao.AulaPraticaDAO;
import com.autoescola.model.Agendamento;
import com.autoescola.model.AulaPratica;
import com.autoescola.model.Instrutor;
import com.autoescola.model.Veiculo;
import com.autoescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class AulaPraticaService {

    private final AgendamentoService agendamentoService = new AgendamentoService();
    private final InstrutorService instrutorService = new InstrutorService();
    private final VeiculoService veiculoService = new VeiculoService();

    public void salvar(AulaPratica aula, Long agendamentoId, Long instrutorId, Long veiculoId) {
        if (aula.getDataHora() == null || aula.getDuracaoHoras() == null) {
            throw new IllegalArgumentException("Dados da aula incompletos.");
        }

        // Regra de Negócio/Integridade: Busca e associa os objetos
        Agendamento agendamento = agendamentoService.buscarPorId(agendamentoId);
        Instrutor instrutor = instrutorService.buscarPorId(instrutorId);
        Veiculo veiculo = veiculoService.buscarPorId(veiculoId);

        if (agendamento == null || instrutor == null || veiculo == null) {
            throw new IllegalArgumentException("Agendamento, Instrutor ou Veículo não encontrados para associação.");
        }

        aula.setAgendamentoPai(agendamento);
        aula.setInstrutor(instrutor);
        aula.setVeiculoUtilizado(veiculo);

        EntityManager em = JPAUtil.getEntityManager();
        AulaPraticaDAO dao = new AulaPraticaDAO(em);
        try {
            em.getTransaction().begin();
            if (aula.getId() == null) {
                dao.persist(aula);
            } else {
                dao.merge(aula);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao salvar Aula Prática: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public List<AulaPratica> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            AulaPraticaDAO dao = new AulaPraticaDAO(em);
            return dao.findAll();
        } finally {
            em.close();
        }
    }

    public AulaPratica buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            AulaPraticaDAO dao = new AulaPraticaDAO(em);
            return dao.find(id);
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        AulaPraticaDAO dao = new AulaPraticaDAO(em);

        try {
            em.getTransaction().begin();
            AulaPratica aula = dao.find(id);
            if (aula == null) throw new IllegalArgumentException("Aula Prática não encontrada.");

            // Uma Aula Prática não tem outras entidades dependendo dela, então a remoção é direta.

            dao.remove(aula);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao remover Aula Prática: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}