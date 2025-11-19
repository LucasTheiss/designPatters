package com.autoescola.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceException;

public class JPAUtil {
    private static EntityManagerFactory FACTORY;
    private static final String PERSISTENCE_UNIT_NAME = "AutoescolaPU";

    private static EntityManagerFactory getFactory() {
        if (FACTORY == null) {
            try {
                FACTORY = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
            } catch (PersistenceException e) {
                throw new RuntimeException(
                    "Erro ao inicializar EntityManagerFactory. " +
                    "Verifique se o arquivo persistence.xml está em src/main/resources/META-INF/persistence.xml " +
                    "e se a unidade de persistência 'AutoescolaPU' está configurada corretamente.", 
                    e
                );
            }
        }
        return FACTORY;
    }

    public static EntityManager getEntityManager() {
        return getFactory().createEntityManager();
    }

    public static void closeEntityManagerFactory() {
        if (FACTORY != null && FACTORY.isOpen()) {
            FACTORY.close();
            FACTORY = null;
        }
    }
}