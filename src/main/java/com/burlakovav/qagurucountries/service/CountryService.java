package com.burlakovav.qagurucountries.service;

import com.burlakovav.qagurucountries.domain.CountryResponse;
import com.burlakovav.qagurucountries.domain.CreateCountryRequest;
import com.burlakovav.qagurucountries.domain.UpdateCountryRequest;
import java.util.List;

public interface CountryService {

  List<CountryResponse> allCountries();

  CountryResponse addCountry(CreateCountryRequest country);

  CountryResponse changeCountry(String code, UpdateCountryRequest country);
}
