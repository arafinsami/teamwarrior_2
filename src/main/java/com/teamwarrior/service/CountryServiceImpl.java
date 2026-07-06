package com.teamwarrior.service;

import com.teamwarrior.entity.Country;
import com.teamwarrior.repository.CountryRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class CountryServiceImpl implements CountryService {

    @Inject
    private CountryRepository countryRepository;

    @Override
    public void save(Country country) {
        countryRepository.save(country);
    }

    @Override
    public Country findById(Long countryId) {
        return countryRepository.findById(countryId);
    }

    @Override
    public void delete(Long countryId) {
        countryRepository.delete(countryId);
    }

    @Override
    public List<Country> findAll() {
        return countryRepository.findAll();
    }
}
