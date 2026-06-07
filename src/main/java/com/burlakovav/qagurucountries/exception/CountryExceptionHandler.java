package com.burlakovav.qagurucountries.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CountryExceptionHandler {

  @ExceptionHandler
  public ResponseEntity handleException(CountryAlreadyExistsException exception) {
    return new ResponseEntity(exception.getMessage(), HttpStatus.CONFLICT);
  }

  @ExceptionHandler
  public ResponseEntity handleException(CountryNotFoundException exception) {
    return new ResponseEntity(exception.getMessage(), HttpStatus.NOT_FOUND);
  }
}
