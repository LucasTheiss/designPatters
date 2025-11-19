package com.autoescola.dao;

import com.autoescola.model.Instrutor;
import jakarta.persistence.EntityManager;

public class InstrutorDAO extends DAO<Instrutor, Long> {
    public InstrutorDAO(EntityManager em) {
        super(em);
    }
}