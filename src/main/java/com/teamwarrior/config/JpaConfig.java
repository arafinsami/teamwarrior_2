package com.teamwarrior.config;

import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.RequestScoped;
import jakarta.enterprise.inject.Disposes;
import jakarta.enterprise.inject.Produces;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ApplicationScoped
public class JpaConfig {

    private static final String PERSISTENCE_UNIT = "persistence-unit";

    private final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory(PERSISTENCE_UNIT);

    public JpaConfig() {
        log.info("Initializing JPA EntityManagerFactory for persistence unit '{}'", PERSISTENCE_UNIT);
    }

    @Produces
    @RequestScoped
    public EntityManager produceEntityManager() {
        log.debug("Creating EntityManager");
        return emf.createEntityManager();
    }

    public void closeEntityManager(@Disposes EntityManager entityManager) {
        if (entityManager != null && entityManager.isOpen()) {
            log.debug("Closing EntityManager");
            entityManager.close();
        }
    }

    @PreDestroy
    public void closeEntityManagerFactory() {
        if (emf != null && emf.isOpen()) {
            log.info("Closing JPA EntityManagerFactory");
            emf.close();
        }
    }
}
