package com.autoescola.service;

import com.autoescola.dao.InstrutorDAO;
import com.autoescola.model.Instrutor;
import com.autoescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class InstrutorService {

    public void salvar(Instrutor instrutor) {
        if (instrutor.getNome() == null || instrutor.getRegistroDetran() == null) {
            throw new IllegalArgumentException("Nome e Registro DETRAN são obrigatórios.");
        }

        EntityManager em = JPAUtil.getEntityManager();
        InstrutorDAO dao = new InstrutorDAO(em);
        try {
            em.getTransaction().begin();
            if (instrutor.getId() == null) {
                dao.persist(instrutor);
            } else {
                dao.merge(instrutor);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao salvar Instrutor: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public List<Instrutor> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            InstrutorDAO dao = new InstrutorDAO(em);
            return dao.findAll();
        } finally {
            em.close();
        }
    }

    public Instrutor buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            InstrutorDAO dao = new InstrutorDAO(em);
            return dao.find(id);
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        InstrutorDAO dao = new InstrutorDAO(em);

        try {
            em.getTransaction().begin();
            Instrutor instrutor = dao.find(id);
            if (instrutor == null) throw new IllegalArgumentException("Instrutor não encontrado.");

            // Regra de Integridade: Verifica Aulas Práticas vinculadas.
            if (!instrutor.getAulasAtribuidas().isEmpty()) {
                throw new IllegalStateException("Restrição de Chave Estrangeira: Instrutor possui aulas atribuídas. Realoque ou remova as aulas primeiro.");
            }

            dao.remove(instrutor);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao remover Instrutor: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}