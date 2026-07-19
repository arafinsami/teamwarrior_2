package com.teamwarrior.repository;

import com.teamwarrior.entity.Country;
import com.teamwarrior.framework.annotation.Pagination;
import com.teamwarrior.framework.annotation.Repository;
import com.teamwarrior.framework.annotation.Transactional;
import com.teamwarrior.framework.jpa.AbstractRepository;
import jakarta.persistence.TypedQuery;

import java.util.List;

@Repository
@Pagination
public class CountryRepository extends AbstractRepository<Country, Long> {

    @Override
    @Transactional
    public void save(Country country) {
        entityManager().persist(country);
    }

    @Override
    @Transactional
    public Country update(Country country) {
        System.out.println(entityManager().getTransaction().isActive());
        return entityManager().merge(country);
    }

    @Override
    @Transactional
    public boolean delete(Long countryId) {
        Country country = findById(countryId);
        if (country == null) {
            return false;
        }
        entityManager().remove(country);
        return true;
    }

    @Transactional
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
    @Transactional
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
    @Transactional
    public long count() {
        TypedQuery<Long> query = entityManager().createQuery("""
                SELECT COUNT(c)
                FROM Country c
                """, Long.class);
        return query.getSingleResult();
    }

    @Transactional
    public List<Country> search(String country, String continent, int page, int size) {
        StringBuilder jpql = new StringBuilder("""
                SELECT c
                FROM Country c
                WHERE 1 = 0
                """);
        if (country != null && !country.isBlank()) {
            jpql.append("""
                         OR LOWER(c.countryName) LIKE :country
                    """);
        }
        if (continent != null && !continent.isBlank()) {
            jpql.append("""
                         OR LOWER(c.continent) LIKE :continent
                    """);
        }
        jpql.append("""
                    ORDER BY c.countryName
                """);

        TypedQuery<Country> query = entityManager().createQuery(jpql.toString(), Country.class);
        if (country != null && !country.isBlank()) {
            query.setParameter("country", "%" + country.trim().toLowerCase() + "%");
        }
        if (continent != null && !continent.isBlank()) {
            query.setParameter("continent", "%" + continent.trim().toLowerCase() + "%");
        }
        query.setFirstResult(page * size);
        query.setMaxResults(size);
        return query.getResultList();
    }

    @Transactional
    public long countSearch(String country, String continent) {
        StringBuilder jpql = new StringBuilder("""
                SELECT COUNT(c)
                FROM Country c
                WHERE 1 = 0
                """);
        if (country != null && !country.isBlank()) {
            jpql.append("""
                         OR LOWER(c.countryName) LIKE :country
                    """);
        }
        if (continent != null && !continent.isBlank()) {
            jpql.append("""
                         OR LOWER(c.continent) LIKE :continent
                    """);
        }
        TypedQuery<Long> query = entityManager().createQuery(jpql.toString(), Long.class);
        if (country != null && !country.isBlank()) {
            query.setParameter("country", "%" + country.trim().toLowerCase() + "%");
        }
        if (continent != null && !continent.isBlank()) {
            query.setParameter("continent", "%" + continent.trim().toLowerCase() + "%");
        }
        return query.getSingleResult();
    }
}
