package com.teamwarrior.query;

import com.teamwarrior.framework.annotation.Transactional;
import com.teamwarrior.projection.CountryProjection;
import com.teamwarrior.repository.CountryRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import jakarta.persistence.TypedQuery;

@ApplicationScoped
public class CountryQuery extends CountryRepository {

    @Transactional
    public List<CountryProjection> projection(int page, int size) {
        TypedQuery<CountryProjection> query = entityManager().createQuery("""
                SELECT new com.teamwarrior.projection.CountryProjection(
                    c.countryId,
                    c.countryName
                )
                FROM Country c
                ORDER BY c.countryName
                """, CountryProjection.class);
        query.setFirstResult(page * size);
        query.setMaxResults(size);
        return query.getResultList();
    }
}