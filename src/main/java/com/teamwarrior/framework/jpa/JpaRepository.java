package com.teamwarrior.framework.jpa;

import java.util.List;

public interface JpaRepository<T, ID> extends RepositoryMarker<T, ID> {
    T findById(ID id);

    void save(T entity);

    T update(T entity);

    boolean delete(ID id);

    List<T> findAll(int page, int size);

    long count();
}
