package com.teamwarrior.repository;

import com.teamwarrior.entity.Country;

import java.util.List;

public interface CountryRepository {
    void save(Country country);

    Country findById(Long countryId);

    void delete(Long countryId);

    List<Country> findAll();
}
