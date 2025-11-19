package com.autoescola.service;

import com.autoescola.dao.CategoriaCNHDAO;
import com.autoescola.model.CategoriaCNH;
import com.autoescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CategoriaCNHService {

    public void salvar(CategoriaCNH categoria) {
        if (categoria.getNome() == null || categoria.getNome().isEmpty()) {
            throw new IllegalArgumentException("Nome da Categoria é obrigatório.");
        }

        EntityManager em = JPAUtil.getEntityManager();
        CategoriaCNHDAO dao = new CategoriaCNHDAO(em);
        try {
            em.getTransaction().begin();
            if (categoria.getId() == null) {
                dao.persist(categoria);
            } else {
                dao.merge(categoria);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao salvar Categoria CNH: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public List<CategoriaCNH> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            CategoriaCNHDAO dao = new CategoriaCNHDAO(em);
            return dao.findAll();
        } finally {
            em.close();
        }
    }

    public CategoriaCNH buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            CategoriaCNHDAO dao = new CategoriaCNHDAO(em);
            return dao.find(id);
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        CategoriaCNHDAO dao = new CategoriaCNHDAO(em);

        try {
            em.getTransaction().begin();
            CategoriaCNH categoria = dao.find(id);
            if (categoria == null) throw new IllegalArgumentException("Categoria não encontrada.");

            // Regra de Integridade: Verifica Candidatos e Veículos vinculados.
            if (!categoria.getCandidatosInteressados().isEmpty() || !categoria.getVeiculosAptos().isEmpty()) {
                throw new IllegalStateException("Restrição de Chave Estrangeira: Existem candidatos ou veículos vinculados a esta categoria.");
            }

            dao.remove(categoria);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao remover Categoria CNH: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}