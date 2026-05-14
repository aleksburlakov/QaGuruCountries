package com.burlakovav.qagurucountries.service;

import com.burlakovav.qagurucountries.domain.Country;
import java.util.List;

public interface CountryService {

  List<Country> allCountries();

  Country addCountry(Country country);

  Country changeCountry(String code, Country country);
}
