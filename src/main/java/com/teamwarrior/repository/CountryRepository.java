package com.teamwarrior.repository;

import com.teamwarrior.entity.Country;
import com.teamwarrior.framework.jpa.AbstractRepository;
import com.teamwarrior.framework.annotation.Repository;
import com.teamwarrior.framework.annotation.Pagination;
import jakarta.persistence.TypedQuery;

import java.util.List;

@Repository
@Pagination
public class CountryRepository extends AbstractRepository<Country, Long> {

    public Country findByName(String name) {
        TypedQuery<Country> query = entityManager().createQuery("""
                SELECT c
                FROM Country c
                WHERE c.countryName = :name
                """, Country.class);
        query.setParameter("name", name);
        return query.getSingleResult();
    }

    @Override
    public List<Country> findAll(int page, int size) {
        TypedQuery<Country> query = entityManager().createQuery("""
                SELECT c
                FROM Country c
                ORDER BY c.countryId
                """, Country.class);
        query.setFirstResult(page * size);
        query.setMaxResults(size);
        return query.getResultList();
    }

    @Override
    public long count() {
        TypedQuery<Long> query = entityManager().createQuery("""
                SELECT COUNT(c)
                FROM Country c
                """, Long.class);
        return query.getSingleResult();
    }
}
