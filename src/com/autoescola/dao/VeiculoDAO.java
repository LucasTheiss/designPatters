package com.autoescola.dao;

import com.autoescola.model.Veiculo;
import jakarta.persistence.EntityManager;

public class VeiculoDAO extends DAO<Veiculo, Long> {
    public VeiculoDAO(EntityManager em) {
        super(em);
    }
}