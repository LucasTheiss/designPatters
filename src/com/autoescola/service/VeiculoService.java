package com.autoescola.service;

import com.autoescola.dao.VeiculoDAO;
import com.autoescola.model.Veiculo;
import com.autoescola.model.CategoriaCNH;
import com.autoescola.util.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;

public class VeiculoService {

    private final CategoriaCNHService categoriaService = new CategoriaCNHService();

    public void salvar(Veiculo veiculo, Long categoriaId) {
        if (veiculo.getPlaca() == null || veiculo.getPlaca().isEmpty()) {
            throw new IllegalArgumentException("A placa do veículo é obrigatória.");
        }

        CategoriaCNH categoria = categoriaService.buscarPorId(categoriaId);
        if (categoria == null) {
            throw new IllegalArgumentException("Categoria CNH do veículo não encontrada.");
        }
        veiculo.setCategoria(categoria);

        EntityManager em = JPAUtil.getEntityManager();
        VeiculoDAO dao = new VeiculoDAO(em);
        try {
            em.getTransaction().begin();
            if (veiculo.getId() == null) {
                dao.persist(veiculo);
            } else {
                dao.merge(veiculo);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao salvar Veículo: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    public List<Veiculo> listarTodos() {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            VeiculoDAO dao = new VeiculoDAO(em);
            return dao.findAll();
        } finally {
            em.close();
        }
    }

    public Veiculo buscarPorId(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            VeiculoDAO dao = new VeiculoDAO(em);
            return dao.find(id);
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        VeiculoDAO dao = new VeiculoDAO(em);

        try {
            em.getTransaction().begin();
            Veiculo veiculo = dao.find(id);
            if (veiculo == null) throw new IllegalArgumentException("Veículo não encontrado.");

            // Regra de Integridade: Verifica Aulas Práticas ou Exames vinculados.
            if (!veiculo.getAulas().isEmpty() || !veiculo.getExames().isEmpty()) {
                throw new IllegalStateException("Restrição de Chave Estrangeira: Veículo possui aulas ou exames. Remova-os primeiro.");
            }

            dao.remove(veiculo);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw new RuntimeException("Erro ao remover Veículo: " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }
}