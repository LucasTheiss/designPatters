package com.autoescola.dao;

import com.autoescola.model.Agendamento;
import jakarta.persistence.EntityManager;

public class AgendamentoDAO extends DAO<Agendamento, Long> {
    public AgendamentoDAO(EntityManager em) {
        super(em);
    }
}