package com.burlakovav.qagurucountries.exception;

public class CountryAlreadyExistsException extends RuntimeException {
  public CountryAlreadyExistsException(String countryCode, String countryName) {
    super(String.format("Страна с кодом '%s' и наименованием '%s' уже существует", countryCode, countryName));
  }
}
