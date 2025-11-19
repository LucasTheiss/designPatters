package com.autoescola.service;

import com.autoescola.dao.AgendamentoDAO;
import com.autoescola.model.Agendamento;
import com.autoescola.model.Candidato;
import com.autoescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class AgendamentoService {

    private final CandidatoService candidatoService = new CandidatoService();

    public void salvar(Agendamento agendamento, Long candidatoId) {
        if (agendamento.getDataHora() == null) {
            throw new IllegalArgumentException("Data e hora são obrigatórias.");
        }

        // Regra de Negócio/Integridade: Busca e associa o Candidato
        Candidato candidato = candidatoService.buscarPorId(candidatoId);
        if (candidato == null) {
            throw new IllegalArgumentException("Candidato com ID " + candidatoId + " não encontrado para agendamento.");
        }
        agendamento.setCandidato(candidato);

        EntityManager em = JPAUtil.getEntityManager();
        AgendamentoDAO dao = new AgendamentoDAO(em);
        try {
            em.getTransaction().begin();
            if (agendamento.getId() == null) {
                dao.persist(agendamento);
            } else {
                dao.merge(agendamento);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao salvar Agendamento: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public List<Agendamento> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            AgendamentoDAO dao = new AgendamentoDAO(em);
            return dao.findAll();
        } finally {
            em.close();
        }
    }

    public Agendamento buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            AgendamentoDAO dao = new AgendamentoDAO(em);
            return dao.find(id);
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        AgendamentoDAO dao = new AgendamentoDAO(em);

        try {
            em.getTransaction().begin();
            Agendamento agendamento = dao.find(id);
            if (agendamento == null) throw new IllegalArgumentException("Agendamento não encontrado.");

            // Regra de Integridade: Verifica se existe uma Aula Prática vinculada.
            if (agendamento.getAulaAssociada() != null) {
                throw new IllegalStateException("Restrição de Chave Estrangeira: Existe uma Aula Prática vinculada a este agendamento. Remova a aula primeiro.");
            }

            dao.remove(agendamento);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao remover Agendamento: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}