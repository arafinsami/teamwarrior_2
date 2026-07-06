package com.teamwarrior.service;

import com.teamwarrior.entity.Country;

import java.util.List;

public interface CountryService {
    void save(Country country);

    Country findById(Long countryId);

    void delete(Long countryId);

    List<Country> findAll();
}
