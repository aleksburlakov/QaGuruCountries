package com.burlakovav.qagurucountries.controller;

import com.burlakovav.qagurucountries.domain.Country;
import com.burlakovav.qagurucountries.service.CountryService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
  public List<Country> all() {
    return countryService.allCountries();
  }

  @PostMapping
  public Country addCountry(@RequestBody Country country) {
    return countryService.addCountry(country);
  }

  @PatchMapping("/{code}")
  public Country changeCountry(@PathVariable String code,
                               @RequestBody Country country) {
    return countryService.changeCountry(code, country);
  }

  @ExceptionHandler
  public String handleException(Exception exception) {
    return exception.getMessage();
  }
}
