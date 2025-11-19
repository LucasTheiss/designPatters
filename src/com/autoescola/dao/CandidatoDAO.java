package com.autoescola.dao;
import com.autoescola.model.Candidato;
import jakarta.persistence.EntityManager;

public class CandidatoDAO extends DAO<Candidato, Long> {
    public CandidatoDAO(EntityManager em) {
        super(em);
    }
}
