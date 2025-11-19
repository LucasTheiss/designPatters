package com.autoescola.service;

import com.autoescola.dao.ExameDAO;
import com.autoescola.model.Candidato;
import com.autoescola.model.Exame;
import com.autoescola.model.Veiculo;
import com.autoescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ExameService {

    private final CandidatoService candidatoService = new CandidatoService();
    private final VeiculoService veiculoService = new VeiculoService();

    public void salvar(Exame exame, Long candidatoId, Long veiculoId) {
        if (exame.getDataExame() == null || exame.getTipo() == null) {
            throw new IllegalArgumentException("Dados do exame incompletos.");
        }

        // Regra de Negócio/Integridade: Busca e associa o Candidato
        Candidato candidato = candidatoService.buscarPorId(candidatoId);
        if (candidato == null) {
            throw new IllegalArgumentException("Candidato não encontrado.");
        }
        exame.setCandidato(candidato);

        // Regra de Negócio/Integridade: Se for exame Prático, associa o Veículo
        if (exame.getTipo().equalsIgnoreCase("Prático")) {
            Veiculo veiculo = veiculoService.buscarPorId(veiculoId);
            if (veiculo == null) {
                throw new IllegalArgumentException("Veículo obrigatório para Exame Prático não encontrado.");
            }
            exame.setVeiculoUsado(veiculo);
        }

        EntityManager em = JPAUtil.getEntityManager();
        ExameDAO dao = new ExameDAO(em);
        try {
            em.getTransaction().begin();
            if (exame.getId() == null) {
                dao.persist(exame);
            } else {
                dao.merge(exame);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao salvar Exame: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public List<Exame> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            ExameDAO dao = new ExameDAO(em);
            return dao.findAll();
        } finally {
            em.close();
        }
    }

    public Exame buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            ExameDAO dao = new ExameDAO(em);
            return dao.find(id);
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        ExameDAO dao = new ExameDAO(em);

        try {
            em.getTransaction().begin();
            Exame exame = dao.find(id);
            if (exame == null) throw new IllegalArgumentException("Exame não encontrado.");

            // Um Exame não tem outras entidades dependendo dele, então a remoção é direta.

            dao.remove(exame);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao remover Exame: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}