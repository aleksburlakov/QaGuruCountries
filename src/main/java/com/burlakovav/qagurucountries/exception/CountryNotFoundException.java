package com.burlakovav.qagurucountries.exception;

public class CountryNotFoundException extends RuntimeException {
  public CountryNotFoundException(String countryCode) {
    super(String.format("Страна с кодом '%s' не найдена", countryCode));
  }
}
