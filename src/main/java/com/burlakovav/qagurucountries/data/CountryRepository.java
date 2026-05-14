package com.burlakovav.qagurucountries.data;

import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<CountryEntity, UUID> {
  Optional<CountryEntity> findByCountryCode(String countryCode);
  boolean existsByCountryCode(String countryCode);
}
