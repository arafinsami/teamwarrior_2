package com.teamwarrior.framework.jpa;

import com.teamwarrior.framework.annotation.Pagination;
import com.teamwarrior.framework.annotation.Transactional;
import jakarta.annotation.PostConstruct;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;

import java.util.List;

public abstract class AbstractRepository<T, ID> implements JpaRepository<T, ID> {

    @Inject
    private EntityManagerProvider provider;

    @Inject
    private RepositoryMetadataResolver metadataResolver;

    private Class<T> entityClass;

    protected EntityManager entityManager() {
        return provider.get();
    }

    @PostConstruct
    protected void initializeRepositoryMetadata() {
        this.entityClass = metadataResolver.resolveEntityClass(getClass());
    }

    @Override
    public T findById(ID id) {
        return entityManager().find(entityClass, id);
    }

    @Override
    @Transactional
    public void save(T entity) {
        entityManager().persist(entity);
    }

    @Override
    @Transactional
    public T update(T entity) {
        return entityManager().merge(entity);
    }

    @Override
    @Transactional
    public boolean delete(ID id) {
        T entity = findById(id);
        if (entity == null) {
            return false;
        }
        entityManager().remove(entity);
        return true;
    }

    @Override
    @Pagination
    public List<T> findAll(int page, int size) {
        String jpql = "SELECT e FROM "
                + entityClass.getSimpleName()
                + " e";
        return entityManager()
                .createQuery(jpql, entityClass)
                .setFirstResult(page * size)
                .setMaxResults(size)
                .getResultList();
    }

    @Override
    public long count() {
        String jpql = "SELECT COUNT(e) FROM "
                + entityClass.getSimpleName()
                + " e";
        return entityManager()
                .createQuery(jpql, Long.class)
                .getSingleResult();
    }
}
