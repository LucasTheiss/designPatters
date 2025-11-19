package com.autoescola.dao;

import com.autoescola.model.AulaPratica;
import jakarta.persistence.EntityManager;

public class AulaPraticaDAO extends DAO<AulaPratica, Long> {
    public AulaPraticaDAO(EntityManager em) {
        super(em);
    }
}