package com.autoescola.dao;

import com.autoescola.model.Exame;
import jakarta.persistence.EntityManager;

public class ExameDAO extends DAO<Exame, Long> {
    public ExameDAO(EntityManager em) {
        super(em);
    }
}