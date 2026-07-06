package com.teamwarrior.repository;

import com.teamwarrior.config.JpaConfig;
import com.teamwarrior.entity.Country;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;

import java.util.List;

@ApplicationScoped
public class CountryRepositoryImpl implements CountryRepository {

    @Override
    public void save(Country country) {
        EntityManager em = JpaConfig.getEntityManager();
        em.getTransaction().begin();
        em.persist(country);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public Country findById(Long countryId) {
        EntityManager em = JpaConfig.getEntityManager();
        Country country = em.find(Country.class, countryId);
        return country;
    }

    @Override
    public void delete(Long countryId) {
        EntityManager em = JpaConfig.getEntityManager();
        em.getTransaction().begin();
        Country country = em.find(Country.class, countryId);
        em.remove(country);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Country> findAll() {
        EntityManager em = JpaConfig.getEntityManager();
        return em.createQuery("select c from Country c")
                .getResultList();
    }
}
