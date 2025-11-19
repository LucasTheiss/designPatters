package com.autoescola.service;

import com.autoescola.dao.CandidatoDAO;
import com.autoescola.model.Candidato;
import com.autoescola.model.CategoriaCNH;
import com.autoescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.util.List;

public class CandidatoService {

    private final CategoriaCNHService categoriaService = new CategoriaCNHService();

    public void salvar(Candidato candidato, Long categoriaPretendidaId) {
        if (candidato.getDataNascimento() == null || candidato.getDataNascimento().isAfter(LocalDate.now().minusYears(18))) {
            throw new IllegalArgumentException("Regra de Negócio: Candidato deve ter no mínimo 18 anos completos.");
        }

        CategoriaCNH categoria = categoriaService.buscarPorId(categoriaPretendidaId);
        if (categoria == null) {
            throw new IllegalArgumentException("Categoria CNH pretendida não encontrada.");
        }
        candidato.setCategoriaPretendida(categoria);

        EntityManager em = JPAUtil.getEntityManager();
        CandidatoDAO dao = new CandidatoDAO(em);

        try {
            em.getTransaction().begin();
            // Salvar/Atualizar (persist/merge)
            if (candidato.getId() == null) {
                dao.persist(candidato);
            } else {
                dao.merge(candidato);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao salvar Candidato: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public Candidato buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            CandidatoDAO dao = new CandidatoDAO(em);
            return dao.find(id);
        } finally {
            em.close();
        }
    }

    public List<Candidato> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            CandidatoDAO dao = new CandidatoDAO(em);
            return dao.findAll();
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        CandidatoDAO dao = new CandidatoDAO(em);

        try {
            em.getTransaction().begin();
            Candidato candidato = dao.find(id);
            if (candidato == null) throw new IllegalArgumentException("Candidato não encontrado.");

            // Regra de Integridade: Verifica Agendamentos ou Exames pendentes.
            if (!candidato.getAgendamentos().isEmpty() || !candidato.getHistoricoExames().isEmpty()) {
                throw new IllegalStateException("Restrição de Chave Estrangeira: Candidato possui agendamentos/exames. Remova-os primeiro.");
            }

            dao.remove(candidato);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao remover Candidato: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}