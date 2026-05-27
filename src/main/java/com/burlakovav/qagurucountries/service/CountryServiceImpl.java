package com.burlakovav.qagurucountries.service;

import com.burlakovav.qagurucountries.data.CountryEntity;
import com.burlakovav.qagurucountries.data.CountryRepository;
import com.burlakovav.qagurucountries.domain.CountryResponse;
import com.burlakovav.qagurucountries.domain.CreateCountryRequest;
import com.burlakovav.qagurucountries.domain.UpdateCountryRequest;
import com.burlakovav.qagurucountries.exception.CountryAlreadyExistsException;
import com.burlakovav.qagurucountries.exception.CountryNotFoundException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CountryServiceImpl implements CountryService {

  private final CountryRepository countryRepository;

  @Autowired
  public CountryServiceImpl(CountryRepository countryRepository) {
    this.countryRepository = countryRepository;
  }

  @Override
  public List<CountryResponse> allCountries() {
    return countryRepository.findAll()
        .stream()
        .map(countryEntity -> new CountryResponse(
            countryEntity.getId(),
            countryEntity.getCountryCode(),
            countryEntity.getCountryName()
        )).toList();
  }

  @Override
  public CountryResponse addCountry(CreateCountryRequest country) {
    if (countryRepository.existsByCountryCode(country.code())) {
      throw new CountryAlreadyExistsException(country.code(), country.name());
    }

    CountryEntity newCountryEntity = new CountryEntity();
    newCountryEntity.setCountryCode(country.code());
    newCountryEntity.setCountryName(country.name());

    CountryEntity savedCountryEntity = countryRepository.save(newCountryEntity);
    return new CountryResponse(savedCountryEntity.getId(),
        savedCountryEntity.getCountryCode(),
        savedCountryEntity.getCountryName());
  }

  @Override
  public CountryResponse changeCountry(String countryCode, UpdateCountryRequest country) {
    CountryEntity countryEntity = countryRepository
        .findByCountryCode(countryCode)
        .orElseThrow(() -> new CountryNotFoundException(countryCode));

    countryEntity.setCountryName(country.name());
    CountryEntity changedCountryEntity = countryRepository.save(countryEntity);
    return new CountryResponse(changedCountryEntity.getId(),
        changedCountryEntity.getCountryCode(),
        changedCountryEntity.getCountryName());
  }
}
