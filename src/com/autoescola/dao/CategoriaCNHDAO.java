package com.autoescola.dao;

import com.autoescola.model.CategoriaCNH;
import jakarta.persistence.EntityManager;

public class CategoriaCNHDAO extends DAO<CategoriaCNH, Long> {
    public CategoriaCNHDAO(EntityManager em) {
        super(em);
    }
}