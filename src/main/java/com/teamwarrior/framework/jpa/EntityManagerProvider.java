package com.teamwarrior.framework.jpa;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ApplicationScoped
public class EntityManagerProvider {

    @Inject
    private EntityManager entityManager;

    public EntityManager get() {
        return entityManager;
    }
}
