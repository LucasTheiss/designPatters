package com.autoescola.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import java.lang.reflect.ParameterizedType;
import java.util.List;

public class DAO<T, I> {
    protected EntityManager em;
    private final Class<T> entityClass;

    @SuppressWarnings("unchecked")
    public DAO(EntityManager em) {
        this.em = em;
        ParameterizedType type = (ParameterizedType) getClass().getGenericSuperclass();
        this.entityClass = (Class<T>) type.getActualTypeArguments()[0];
    }

    // C - Create
    public void persist(T entity) {
        em.persist(entity);
    }

    // R - Read (Buscar por ID)
    public T find(I id) {
        return em.find(entityClass, id);
    }

    // R - Read (Buscar Todos)
    public List<T> findAll() {
        String jpql = "SELECT o FROM " + entityClass.getSimpleName() + " o";
        return em.createQuery(jpql, entityClass).getResultList();
    }

    // U - Update
    public T merge(T entity) {
        return em.merge(entity);
    }

    // D - Delete
    public void remove(T entity) {
        // Garantir que a entidade esteja no estado Managed para remover
        em.remove(em.contains(entity) ? entity : em.merge(entity));
    }

    // Helper para transações (opcional, pode ser movido para o Service)
    public void executeTransaction(Runnable action) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            action.run();
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw new RuntimeException("Erro na transação de persistência.", e);
        }
    }
}
