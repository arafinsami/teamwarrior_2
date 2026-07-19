package com.teamwarrior.service;

import com.teamwarrior.entity.Country;
import com.teamwarrior.repository.CountryRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class CountryService {

    @Inject
    private CountryRepository countryRepository;

    public void save(Country country) {
        countryRepository.save(country);
    }

    public Country update(Country country) {
        return countryRepository.update(country);
    }

    public Country findById(Long id) {
        return countryRepository.findById(id);
    }

    public boolean delete(Long id) {
        return countryRepository.delete(id);
    }

    public List<Country> findAll(int page, int size) {
        return countryRepository.findAll(page, size);
    }

    public long count() {
        return countryRepository.count();
    }

    public Country findByName(String name) {
        return countryRepository.findByName(name);
    }

    public List<Country> search(String country, String continent, int page, int size) {
        return countryRepository.search(country, continent, page, size);
    }

    public long countSearch(String country, String continent) {
        return countryRepository.countSearch(country, continent);
    }
}