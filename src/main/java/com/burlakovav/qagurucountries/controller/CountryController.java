package com.burlakovav.qagurucountries.controller;

import com.burlakovav.qagurucountries.domain.CountryResponse;
import com.burlakovav.qagurucountries.domain.CreateCountryRequest;
import com.burlakovav.qagurucountries.domain.UpdateCountryRequest;
import com.burlakovav.qagurucountries.service.CountryService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/countries")
public class CountryController {

  private final CountryService countryService;

  @Autowired
  CountryController(CountryService countryService) {
    this.countryService = countryService;
  }

  @GetMapping
  public List<CountryResponse> all() {
    return countryService.allCountries();
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public CountryResponse addCountry(@RequestBody CreateCountryRequest country) {
    return countryService.addCountry(country);
  }

  @PatchMapping("/{code}")
  public CountryResponse changeCountry(@PathVariable String code,
                                       @RequestBody UpdateCountryRequest country) {
    return countryService.changeCountry(code, country);
  }
}
